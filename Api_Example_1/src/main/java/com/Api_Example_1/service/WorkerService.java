package com.Api_Example_1.service;

import com.Api_Example_1.dto.WorkerDto;
import com.Api_Example_1.entity.Worker;
import com.Api_Example_1.exceptions.resourceNotFound;
import com.Api_Example_1.repository.WorkerRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkerService {

    private WorkerRepository workerRepository;

    public WorkerService(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    public String saveWorker(WorkerDto workerDto) {
        Worker w = new Worker();
        BeanUtils.copyProperties(workerDto, w);
        workerRepository.save(w);
        return "done";

    }
    public void deleteWorker(Long id){
        workerRepository.deleteById(id);

    }

   public List<Worker> getAllWorker(int pageNumber, int pageSize) {
      Pageable pageable = PageRequest.of(pageNumber,pageSize);
       Page<Worker> all = workerRepository.findAll(pageable);
       List<Worker> workers = all.getContent();
       return workers;



   }

   public WorkerDto updateWorker(Long id, WorkerDto dto) {
       Worker worker = workerRepository.findById(id).get();
       worker.setName(dto.getName());
       worker.setEmail(dto.getEmail());
       worker.setMobile(dto.getMobile());
       Worker save = workerRepository.save(worker);

       WorkerDto w = new WorkerDto();
       BeanUtils.copyProperties(save, w);
       return w;


   }
    public WorkerDto updatePartialWorker(Long id, WorkerDto dto) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        if (dto.getName() != null) worker.setName(dto.getName());
        if (dto.getEmail() != null) worker.setEmail(dto.getEmail());
        if (dto.getMobile() != null) worker.setMobile(dto.getMobile());

        Worker saved = workerRepository.save(worker);
        WorkerDto res = new WorkerDto();
        BeanUtils.copyProperties(saved, res);
        return res;
    }

    public Worker getWorkerById(Long id) {
        Worker worker = workerRepository.findById(id).orElseThrow(
                () -> new resourceNotFound("record Not available")
        );
        return worker;


    }





}
