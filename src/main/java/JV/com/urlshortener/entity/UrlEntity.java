package JV.com.urlshortener.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "urls")
@Builder
public class UrlEntity {

    @Id
    private String id;

    private String fullUrl;

    @Indexed(expireAfter = "15m")
    private LocalDateTime expiresAt;
}
