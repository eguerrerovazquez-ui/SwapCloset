package es.safareyes.swapcloset.servicios;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class ClaudinaryServiceImpl {

        private final Cloudinary cloudinary;

        public ClaudinaryServiceImpl(
                @Value("${CLOUD_NAME}") String cloudName,
                @Value("${API_KEY}") String apiKey,
                @Value("${API_SECRET}") String apiSecret) {
                this.cloudinary = new Cloudinary(ObjectUtils.asMap(
                        "cloud_name", cloudName,
                        "api_key", apiKey,
                        "api_secret", apiSecret,
                        "secure", true
                ));
        }

        public String upload(MultipartFile file) throws IOException {
            if (file == null || file.isEmpty()) {
                return null;
            }
            Map result = cloudinary.uploader().upload(file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto"));
            return (String) result.get("secure_url");
        }

}
