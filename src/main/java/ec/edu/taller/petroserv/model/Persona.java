package ec.edu.taller.petroserv.model;

import jakarta.persistence.*;

@Entity
@Table(name = "persona")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 10, unique = true)
    private String cedula;

    @Column(nullable = false, length = 80)
    private String nombres;

    @Column(nullable = false, length = 60)
    private String ciudad;

    @Column(nullable = false, length = 10)
    private String celular;

    @Column(nullable = false)
    private Integer edad;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "empresa_operadora_id", nullable = false)
    private EmpresaOperadora empresaOperadora;

    protected Persona() {
    }

    public Persona(String cedula, String nombres, String ciudad, String celular, Integer edad, EmpresaOperadora empresaOperadora) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.ciudad = ciudad;
        this.celular = celular;
        this.edad = edad;
        this.empresaOperadora = empresaOperadora;
    }

    public Long getId() { return id; }
    public String getCedula() { return cedula; }
    public String getNombres() { return nombres; }
    public String getCiudad() { return ciudad; }
    public String getCelular() { return celular; }
    public Integer getEdad() { return edad; }
    public EmpresaOperadora getEmpresaOperadora() { return empresaOperadora; }

    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setCelular(String celular) { this.celular = celular; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public void setEmpresaOperadora(EmpresaOperadora empresaOperadora) { this.empresaOperadora = empresaOperadora; }
}

