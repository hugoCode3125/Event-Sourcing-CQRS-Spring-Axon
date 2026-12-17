package ma.enset.eventsourcingcqrsspringaxon.command.controller;

import ma.enset.eventsourcingcqrsspringaxon.command.commands.AddAccountCommand;
import ma.enset.eventsourcingcqrsspringaxon.command.dtos.AddNewAccountRequestDto;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands")
public class AccountCommandController {
    private CommandGateway commandGateway;

    public AccountCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public  CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDto requestDto) {
        CompletableFuture<String> response = commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                requestDto.initialBalance(),
                requestDto.currency()

        ));
        return response;
    }


}
