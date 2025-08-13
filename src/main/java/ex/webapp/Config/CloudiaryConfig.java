package ex.webapp.Config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudiaryConfig {
    private static final String CLOUD_NAME="dkzqb6vop";
    private static final String API_KEY="683247829895637";
    private static final String API_SECRET="Ngdg7x-mlpfnbImwlhX1ltkYLwQ";

    @Bean
    public Cloudinary cloudinary(){
        return new Cloudinary(ObjectUtils.asMap("cloud_name", CLOUD_NAME,
                "api_key",API_KEY,
                "api_secret",API_SECRET));
    }
}
