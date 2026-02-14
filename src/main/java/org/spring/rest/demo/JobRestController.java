package org.spring.rest.demo;

import org.spring.rest.demo.model.JobPost;
import org.spring.rest.demo.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService jobService;

    @GetMapping(path="jobPosts",produces = {"application/json"})
    public List<JobPost> getAllJobs()
    {
        return jobService.getAllJob();
    }

    @GetMapping("jobPosts/{postId}")
    public JobPost getJobById(@PathVariable int postId)
    {
        return jobService.getJob(postId);
    }

    @PostMapping(path="jobPost",consumes = {"application/xml"})
    public void addJob(@RequestBody JobPost jobPost){
        jobService.addJob(jobPost);
    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost)
    {
        jobService.updateJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId){
        jobService.deleteJob(postId);
        return "Job Deleted Successfully";
    }

    @GetMapping("load")
    public String loadData(){
        jobService.load();
        return "Loading Data";
    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost>searchByKeyword(@PathVariable String keyword){
        return jobService.search(keyword);
    }
}
