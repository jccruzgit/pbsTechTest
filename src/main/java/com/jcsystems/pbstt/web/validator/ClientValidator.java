package com.jcsystems.pbstt.web.validator;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("clientValidator")
public class ClientValidator implements Validator {

    @Override
    public void validate(FacesContext ctx, UIComponent comp, Object value) {
        if (value == null) return;
        String v = String.valueOf(value);
        if (!v.matches("^\\d{1,12}$")) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_WARN,
                    "Cliente no válido", "Debe contener solo dígitos (1–12)."));
        }
    }
}
