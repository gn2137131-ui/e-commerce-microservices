package com.rainbowforest.recommendationservice.service;

import com.rainbowforest.recommendationservice.model.Product;
import com.rainbowforest.recommendationservice.model.Recommendation;
import com.rainbowforest.recommendationservice.model.User;
import com.rainbowforest.recommendationservice.repository.RecommendationRepository;
import org.junit.jupiter.api.BeforeEach; // 1. ĐỔI TỪ @Before SANG @BeforeEach
import org.junit.jupiter.api.Test;       // 2. ĐỔI GÓI IMPORT @Test SANG JUPITER
import org.junit.jupiter.api.extension.ExtendWith; // 3. DÙNG EXTENDWITH THAY CHO RUNWITH
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension; // 3. THƯ VIỆN MOCKITO MỚI CHO JUNIT 5
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals; // 4. ĐỔI SANG ASSERTIONS CỦA JUNIT 5
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // 5. TỐI ƯU: Đã thay thế @RunWith(SpringRunner.class) và @SpringBootTest
public class RecommendationServiceTests {

    private final Long RECOMMENDATION_ID = 1L;
    private final Integer RATING = 5;
    private final String PRODUCT_NAME = "testProduct";
    private final String USER_NAME = "testUser";
    private User user;
    private Product product;
    private Recommendation recommendation;
    private List<Recommendation> recommendations;

    @Mock
    private RecommendationRepository repository;

    @InjectMocks
    private RecommendationServiceImpl recommendationService;

    @BeforeEach // 1. SỬA ĐỔI ANNOTATION CHẠY TRƯỚC MỖI HÀM TEST
    public void setUp(){
        user = new User();
        user.setUserName(USER_NAME);
        product = new Product();
        product.setProductName(PRODUCT_NAME);
        recommendation = new Recommendation();
        recommendation.setId(RECOMMENDATION_ID);
        recommendation.setUser(user);
        recommendation.setProduct(product);
        recommendation.setRating(RATING);
        recommendations = new ArrayList<>();
        recommendations.add(recommendation);
    }

    @Test
    public void get_all_recommendation_by_product_name_test(){
        //given
        when(repository.findAllRatingByProductName(anyString())).thenReturn(recommendations);

        //when
        List<Recommendation> foundRecommendations = recommendationService.getAllRecommendationByProductName(PRODUCT_NAME);

        //then
        assertEquals(RECOMMENDATION_ID, foundRecommendations.get(0).getId());
        assertEquals(PRODUCT_NAME, foundRecommendations.get(0).getProduct().getProductName());
        assertEquals(USER_NAME, foundRecommendations.get(0).getUser().getUserName());
        Mockito.verify(repository, Mockito.times(1)).findAllRatingByProductName(anyString());
        Mockito.verifyNoMoreInteractions(repository);
    }

    @Test
    public void save_recommendation_test(){
        //given
        when(repository.save(any(Recommendation.class))).thenReturn(recommendation);

        //when
        Recommendation found = recommendationService.saveRecommendation(recommendation);

        //then
        assertEquals(RECOMMENDATION_ID, found.getId());
        assertEquals(PRODUCT_NAME, found.getProduct().getProductName());
        assertEquals(USER_NAME, found.getUser().getUserName());
        Mockito.verify(repository, Mockito.times(1)).save(any(Recommendation.class));
        Mockito.verifyNoMoreInteractions(repository);
    }
}