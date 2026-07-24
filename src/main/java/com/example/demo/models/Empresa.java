package com.example.demo.models;

public class Empresa {
    private int id;
    private int usuarioId;
    private String nombreEmpresa;
    private String descripcion;
    private String industria;
    private String sitioWeb;
    private String telefonoContacto;
    private String direccion;
    private String rangoEmpleados;
    private String clasificacionEmpresa;
    private String tipoEntidad;
    private boolean aceptaTerminos;

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getIndustria() { return industria; }
    public void setIndustria(String industria) { this.industria = industria; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public String getTelefonoContacto() { return telefonoContacto; }
    public void setTelefonoContacto(String telefonoContacto) { this.telefonoContacto = telefonoContacto; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getRangoEmpleados() { return rangoEmpleados; }
    public void setRangoEmpleados(String rangoEmpleados) { this.rangoEmpleados = rangoEmpleados; }

    public String getClasificacionEmpresa() { return clasificacionEmpresa; }
    public void setClasificacionEmpresa(String clasificacionEmpresa) { this.clasificacionEmpresa = clasificacionEmpresa; }

    public String getTipoEntidad() { return tipoEntidad; }
    public void setTipoEntidad(String tipoEntidad) { this.tipoEntidad = tipoEntidad; }

    public boolean isAceptaTerminos() { return aceptaTerminos; }
    public void setAceptaTerminos(boolean aceptaTerminos) { this.aceptaTerminos = aceptaTerminos; }
}