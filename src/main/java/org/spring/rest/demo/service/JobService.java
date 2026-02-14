package org.spring.rest.demo.service;

import org.spring.rest.demo.model.JobPost;
import org.spring.rest.demo.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public void addJob(JobPost jobPost){
        jobRepository.save(jobPost);
        System.out.println("Job Added Successfully");
        System.out.println("Job Post: " + jobPost);
    }
    public List<JobPost>getAllJob(){
        return jobRepository.findAll();
    }

    public JobPost getJob(int i) {
        return jobRepository.findById(i).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        jobRepository.save(jobPost);
    }

    public void deleteJob(int postId) {
        jobRepository.deleteById(postId);
    }


    public void load() {
        List<JobPost> JobPosts = new ArrayList<JobPost>(List.of(
                new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                        List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
                new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
                        3, List.of("HTML", "CSS", "JavaScript", "React")))
        );
        jobRepository.saveAll(JobPosts);
    }

    public List<JobPost> search(String keyword) {
        return jobRepository.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }
}
