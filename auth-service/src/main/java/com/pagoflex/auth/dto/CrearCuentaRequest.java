package com.pagoflex.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class CrearCuentaRequest extends RegistroRequest {

    @NotBlank(message = "El rol es obligatorio")
    private String rol;

    private Long empresaId;

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }
}
