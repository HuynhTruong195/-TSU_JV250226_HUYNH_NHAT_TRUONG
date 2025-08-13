package ex.webapp.Service.Imp;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import ex.webapp.Service.UploadFileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class UploadFileServideImp implements UploadFileService {
    private final Cloudinary cloudinary;

    public UploadFileServideImp(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override
    public String uploadFile(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename != null && originalFilename.contains(".")) {
            originalFilename = originalFilename.substring(0,originalFilename.lastIndexOf("."));
        }
        Map cloudiaryParams = ObjectUtils.asMap("food_id", originalFilename);
        Map cloudResult = null;
        try {
            cloudResult = cloudinary.uploader().upload(file.getBytes(),cloudiaryParams);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return cloudResult.get("url").toString();
    }
}
