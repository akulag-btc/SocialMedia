package com.btc.socialmedia.service.impl;

import com.btc.socialmedia.dto.PostReportDto;
import com.btc.socialmedia.dto.UserReportDto;
import com.btc.socialmedia.entity.User;
import com.btc.socialmedia.service.ReportService;
import com.btc.socialmedia.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JsonDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public byte[] generateUserReport(Long userId) throws Exception {

        // 1️⃣ Fetch user
        User user = userService.getUserById(userId);

        if (user.getUserPosts() == null || user.getUserPosts().isEmpty()) {
            throw new RuntimeException("No posts found for user " + userId);
        }

        // 2️⃣ Entity → DTO
        UserReportDto reportDto = mapToReportDto(user);

        // 3️⃣ DTO → JSON
        String json = objectMapper.writeValueAsString(reportDto);
        byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);

        // 🔴 IMPORTANT: TWO DIFFERENT STREAMS
        InputStream mainJsonStream =
                new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8));

        InputStream postsJsonStream =
                new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8));

        // 4️⃣ Two JsonDataSources
        JsonDataSource mainDataSource =
                new JsonDataSource(mainJsonStream);

        JsonDataSource postsDataSource =
                new JsonDataSource(postsJsonStream, "$.posts");

        // 5️⃣ Compile reports
        JasperReport mainReport =
                JasperCompileManager.compileReport(
                        new ClassPathResource("reports/user_report.jrxml")
                                .getInputStream()
                );

        JasperReport listSubReport =
                JasperCompileManager.compileReport(
                        new ClassPathResource("reports/user_list.jrxml")
                                .getInputStream()
                );

        JasperReport tableSubReport =
                JasperCompileManager.compileReport(
                        new ClassPathResource("reports/user_table.jrxml")
                                .getInputStream()
                );

        // 6️⃣ Parameters
        Map<String, Object> params = new HashMap<>();

        InputStream logoStream = null;
        String[] extensions = {"png", "jpg"};

        for (String ext : extensions) {
            try {
                String imageFile = "reports/images/download_" + userId + "." + ext;
                logoStream = new ClassPathResource(imageFile).getInputStream();
                break; // found, exit loop
            } catch (IOException ignored) {}
        }

        if (logoStream == null) {
            // fallback to default.png
            logoStream = new ClassPathResource("reports/images/default.png").getInputStream();
        }

        params.put("LOGO", logoStream);

        params.put("s_subReport1", listSubReport);
        params.put("s_subReport2", tableSubReport);

        // ✅ VERY IMPORTANT PARAM
//        params.put("POSTS_DS", postsDataSource);

        // 7️⃣ Fill report
        JasperPrint print =
                JasperFillManager.fillReport(
                        mainReport,
                        params,
                        mainDataSource
                );

        // 8️⃣ Export PDF
        return JasperExportManager.exportReportToPdf(print);
    }

    // -------------------------------
    // ENTITY → DTO MAPPING
    // -------------------------------
    private UserReportDto mapToReportDto(User user) {

        UserReportDto dto = new UserReportDto();
        dto.setUserId(user.getUserId());
        dto.setUserName(user.getUserName());
        dto.setUserEmail(user.getUserEmail());
        dto.setUserCreatedAt(user.getUserCreatedAt());
        dto.setUserLoggedIn(user.getUserLoggedIn());
        dto.setUserGender(user.getUserGender());
        dto.setUserAccountType(user.getUserAccountType());
        dto.setUserPhoto(user.getUserPhoto());
        dto.setUserOpted(user.getUserOpted());

        List<PostReportDto> postDtos =
                user.getUserPosts().stream().map(post -> {
                    PostReportDto p = new PostReportDto();
                    p.setPostId(post.getPostId());
                    p.setPostTitle(post.getPostTitle());
                    p.setPostContent(post.getPostContent());
                    p.setPostCreatedAt(post.getPostCreatedAt());
                    p.setPostUpdatedAt(post.getPostUpdatedAt());
                    return p;
                }).toList();

        dto.setPosts(postDtos);
        return dto;
    }
}
