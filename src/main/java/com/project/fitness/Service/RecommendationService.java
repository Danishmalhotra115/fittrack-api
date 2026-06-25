package com.project.fitness.Service;


import com.project.fitness.Model.Activity;
import com.project.fitness.Model.Recommendation;
import com.project.fitness.Model.User;
import com.project.fitness.Repository.ActivityRepository;
import com.project.fitness.Repository.RecommendationRepository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.dto.RecommendationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private  UserRepository userRepository;
    private  ActivityRepository activityRepository;

    public RecommendationService(UserRepository userRepository, ActivityRepository activityRepository, RecommendationRepository recommendationRepository){
        this.userRepository=userRepository;
        this.activityRepository=activityRepository;
        this.recommendationRepository = recommendationRepository;
    }



    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("User Not Found Excepetion"));
        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(()->new RuntimeException("Activity Not Found Excepetion"));

        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .build();

                Recommendation savedRecommendation = recommendationRepository.save(recommendation);

                return savedRecommendation;
    }

    public List<Recommendation> getUserRecommendation(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
