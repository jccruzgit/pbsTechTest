package com.jcsystems.pbstt.web.validator;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("accountValidator")
public class AccountValidator implements Validator<Object> {

    @Override
    public void validate(FacesContext ctx, UIComponent comp, Object value) {
        if (value == null) return;
        String v = String.valueOf(value);
        if (!v.matches("^[A-Za-z0-9]{6,20}$")) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_WARN,
                    "Cuenta no válida", "Use 6–20 caracteres alfanuméricos, sin espacios."));
        }
    }
}
