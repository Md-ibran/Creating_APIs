package com.Api_Example_1.controller;

import com.Api_Example_1.dto.ApiResponse;
import com.Api_Example_1.dto.WorkerDto;
import com.Api_Example_1.entity.Worker;
import com.Api_Example_1.service.WorkerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/worker")
public class WorkerController {

    private WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<?>> saveWorker(@Valid @RequestBody WorkerDto workerDto,
                                                          BindingResult result


    ) {

        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            List<FieldError> fieldErrors = result.getFieldErrors();

            for (FieldError e : fieldErrors) {
                errors.put(e.getField(), e.getDefaultMessage());
            }
            ApiResponse<Map<String, String>> response = new ApiResponse<>();
            response.setMessage("Done");
            response.setData(errors);
            response.setStatus(500);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        String returnValue = workerService.saveWorker(workerDto);
        if (returnValue != null) {
            ApiResponse<String> response = new ApiResponse<>();
            response.setMessage("Done");
            response.setData("Saved");
            response.setStatus(201);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            ApiResponse<String> response = new ApiResponse<>();
            response.setMessage("Done");
            response.setData("Dupicate Entry");
            response.setStatus(201);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<String>> deleteWorker(@RequestParam Long id) {
        ApiResponse<String> response = new ApiResponse<>();
        response.setMessage("Done");
        response.setData("deleted");
        response.setStatus(200);
        workerService.deleteWorker(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
//http://localhost:8080/api/v1/worker/All?pageNumber=2&pageSize=4
    @GetMapping("/All")
    public ResponseEntity<ApiResponse<List<Worker>>> getAllWorker(
            @RequestParam(name = "pageNumber",  required = false,defaultValue = "0")int pageNumber,
            @RequestParam(name = "pageSize",required = false,defaultValue = "3")int pageSize




    ){
        List<Worker>  allWorker =workerService.getAllWorker(pageNumber, pageSize);
        ApiResponse<List<Worker>> response = new ApiResponse<>();
        response.setMessage("Done");
        response.setData(allWorker);
        response.setStatus(200);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<WorkerDto>> updateWorker(@RequestParam Long id,@RequestBody WorkerDto dto) {
        WorkerDto workerDto = workerService.updateWorker(id, dto);
        ApiResponse<WorkerDto> response = new ApiResponse<>();
        response.setMessage("Done");
        response.setData(workerDto);
        response.setStatus(200);
        return new ResponseEntity<>(response, HttpStatus.OK);


    }

    @PatchMapping("/update")
    public ResponseEntity<ApiResponse<WorkerDto>> updatePartialWorker(
            @RequestParam Long id,
            @RequestBody WorkerDto dto) {

        WorkerDto workerDto = workerService.updatePartialWorker(id, dto);

        ApiResponse<WorkerDto> response = new ApiResponse<>();
        response.setMessage("Updated Successfully");
        response.setData(workerDto);
        response.setStatus(200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getbyid")
    public ResponseEntity<ApiResponse<Worker>> getWorkerById(@RequestParam Long id) {
       Worker workerById = workerService.getWorkerById(id);
       ApiResponse<Worker> response = new ApiResponse<>();
       response.setMessage("fetched");
       response.setData(workerById);
       response.setStatus(200);
       return new ResponseEntity<>(response, HttpStatus.OK);


    }

}
