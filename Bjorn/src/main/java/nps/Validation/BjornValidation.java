package npc.validation;

import npc.core.Bjorn;
import npc.config.BjornConfig;

import java.util.ArrayList;
import java.util.List;

public class BjornValidation {

    public List<String> validate(
        Bjorn bjorn,
        BjornConfig config
    ) {
        List<String> errors = new ArrayList<>();

        if (bjorn == null) {
            errors.add("Bjorn instance is missing");
        }

        if (config == null) {
            errors.add("Bjorn configuration is missing");
        }

        if (bjorn != null) {
            if (bjorn.getId() == null || bjorn.getId().isBlank()) {
                errors.add("Bjorn ID is missing");
            }

            if (bjorn.getName() == null || bjorn.getName().isBlank()) {
                errors.add("Bjorn name is missing");
            }
        }

        if (config != null) {
            if (config.getId() == null || config.getId().isBlank()) {
                errors.add("Configuration ID is missing");
            }

            if (config.getName() == null || config.getName().isBlank()) {
                errors.add("Configuration name is missing");
            }
        }

        return errors;
    }

    public boolean isValid(Bjorn bjorn, BjornConfig config) {
        return validate(bjorn, config).isEmpty();
    }
}