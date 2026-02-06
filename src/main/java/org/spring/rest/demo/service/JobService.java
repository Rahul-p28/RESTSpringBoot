package org.spring.rest.demo.service;

import org.spring.rest.demo.model.JobPost;
import org.spring.rest.demo.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public void addJob(JobPost jobPost){
        jobRepository.addJob(jobPost);
        System.out.println("Job Added Successfully");
        System.out.println("Job Post: " + jobPost);
    }
    public List<JobPost>getAllJob(){
        return jobRepository.getAllJob();
    }

    public JobPost getJob(int i) {
        return jobRepository.getJob(i);
    }

    public void updateJob(JobPost jobPost) {
        jobRepository.updateJob(jobPost);
    }

    public void deleteJob(int postId) {
        jobRepository.deleteJob(postId);
    }
}
