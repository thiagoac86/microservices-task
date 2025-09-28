package com.rocketseat.service_task.api.assembler;

import com.rocketseat.service_task.api.model.input.TaskRequest;
import com.rocketseat.service_task.domain.model.Task;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskRequestDisassembler {

    @Autowired
    private ModelMapper modelMapper;

    public Task toDomainObject(TaskRequest taskRequest) {
        return modelMapper.map(taskRequest, Task.class);
    }

}
