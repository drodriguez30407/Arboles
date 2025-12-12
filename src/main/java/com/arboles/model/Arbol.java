package com.arboles.model;

public class Arbol {
    private Integer id;
    private String nombreComun;
    private String tipoFlor;
    private String durezaMadera;
    private Double alturaPromedio; 
    private String imagen;         

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombreComun() { return nombreComun; }
    public void setNombreComun(String nombreComun) { this.nombreComun = nombreComun; }

    public String getTipoFlor() { return tipoFlor; }
    public void setTipoFlor(String tipoFlor) { this.tipoFlor = tipoFlor; }

    public String getDurezaMadera() { return durezaMadera; }
    public void setDurezaMadera(String durezaMadera) { this.durezaMadera = durezaMadera; }

    public Double getAlturaPromedio() { return alturaPromedio; }
    public void setAlturaPromedio(Double alturaPromedio) { this.alturaPromedio = alturaPromedio; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}
