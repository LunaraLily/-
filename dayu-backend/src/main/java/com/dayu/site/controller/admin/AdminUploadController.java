package com.dayu.site.controller.admin;

import com.dayu.site.common.BusinessException;
import com.dayu.site.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * 后台图片上传接口
 */
@RestController
@RequestMapping("/api/admin")
public class AdminUploadController {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "gif", "webp", "svg");

    @Value("${dayu.upload.path}")
    private String uploadPath;

    @Value("${dayu.upload.url-prefix}")
    private String urlPrefix;

    @PostMapping("/upload")
    public Result<Map<String, String>> upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("请选择要上传的图片");
        }
        String originalName = StringUtils.hasText(file.getOriginalFilename())
                ? file.getOriginalFilename() : "image.png";
        String extension = StringUtils.getFilenameExtension(originalName);
        extension = extension == null ? "" : extension.toLowerCase(Locale.ROOT);
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new BusinessException("仅支持 jpg、png、gif、webp、svg 格式的图片");
        }

        String folder = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        Path directory = Paths.get(uploadPath, folder).toAbsolutePath().normalize();
        Files.createDirectories(directory);

        String fileName = UUID.randomUUID().toString().replace("-", "") + "." + extension;
        file.transferTo(directory.resolve(fileName).toFile());

        String url = urlPrefix + "/" + folder + "/" + fileName;
        return Result.success("上传成功", Map.of("url", url, "name", originalName));
    }
}
