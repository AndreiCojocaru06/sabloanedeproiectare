package ro.uvt.travel.commands;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class SynchronousCommandExecutor implements CommandExecutor {

    @Override
    @Transactional
    public <T> T execute(Command<T> command) {
        return command.execute();
    }
}
