package atm.gob.ec.users.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CL_PERSONAS")
public class ClPersonas {

	@Id
    @Column(name="ID_PERSONA")	
	private Long id_persona;
    
	@Column(name="APELLIDO1")
	private String apellido1;
	
    @Column(name="APELLIDO2")
	private String apellido2;
	
    @Column(name="NOMBRES")
	private String nombres;
	
    @Column(name="NOMBRE_COMPLETO")
	private String nombre_completo;
	
    @Column(name="IDENTIFICACION")
	private String identificacion;
	
    @Column(name="TIPO_PERSONA")
	private String tipo_persona;
	
    @Column(name="ESTADO")
	private String estado;
	
    @Column(name="FECHA_INACTIVO")
	private Date fecha_inactivo;
	
    @Column(name="FECHA_INSCRIPCION")
	private Date fecha_inscripcion;
	
    @Column(name="ID_IDENTIFICACION")
	private String id_identificacion;
	
    @Column(name="ID_CLASE_PERSONA")
	private String id_clase_persona;
	
    @Column(name="NIVEL_CONFORMIDAD")
	private Long nivel_conformidad;
	
    @Column(name="NOMBRE_FACTURA")
	private String nombre_factura;
	
    @Column(name="NOMBRE_COMERCIAL")
	private String nombre_comercial;
	
    @Column(name="CODIGO_ALTERNO")
	private String codigo_alterno;
	
    @Column(name="AUDIT_USUARIO_INGRESO")
	private String audit_usuario_ingreso;
	
    @Column(name="AUDIT_USUARIO_MODIFICACION")
	private String audit_usuario_modificacion;
	
    @Column(name="AUDIT_TERMINAL_INGRESO")
	private String audit_terminal_ingreso;
	
    @Column(name="AUDIT_TERMINAL_MODIFICACION")
	private String audit_terminal_modificacion;
	
    @Column(name="AUDIT_FECHA_INGRESO")
	private Date audit_fecha_ingreso;
	
    @Column(name="AUDIT_FECHA_MODIFICACION")
	private Date audit_fecha_modificacion;
	
    @Column(name="AUDIT_SERVIDOR_INGRESO")
	private String audit_servidor_ingreso;
	
    @Column(name="AUDIT_SERVIDOR_MODIFICACION")
	private String audit_servidor_modificacion;
	
    @Column(name="FECHA_ULTIMA_ACTUALIZACION")
	private Date fecha_ultima_actualizacion;

	@Override
	public String toString() {
		return "ClPersonas [id_persona=" + id_persona + ", nombre_completo=" + nombre_completo + ", identificacion="
				+ identificacion + ", estado=" + estado + ", id_identificacion=" + id_identificacion + "]";
	}

	public Long getId_persona() {
		return id_persona;
	}

	public void setId_persona(Long id_persona) {
		this.id_persona = id_persona;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getNombre_completo() {
		return nombre_completo;
	}

	public void setNombre_completo(String nombre_completo) {
		this.nombre_completo = nombre_completo;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}

	public String getTipo_persona() {
		return tipo_persona;
	}

	public void setTipo_persona(String tipo_persona) {
		this.tipo_persona = tipo_persona;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFecha_inactivo() {
		return fecha_inactivo;
	}

	public void setFecha_inactivo(Date fecha_inactivo) {
		this.fecha_inactivo = fecha_inactivo;
	}

	public Date getFecha_inscripcion() {
		return fecha_inscripcion;
	}

	public void setFecha_inscripcion(Date fecha_inscripcion) {
		this.fecha_inscripcion = fecha_inscripcion;
	}

	public String getId_identificacion() {
		return id_identificacion;
	}

	public void setId_identificacion(String id_identificacion) {
		this.id_identificacion = id_identificacion;
	}

	public String getId_clase_persona() {
		return id_clase_persona;
	}

	public void setId_clase_persona(String id_clase_persona) {
		this.id_clase_persona = id_clase_persona;
	}

	public Long getNivel_conformidad() {
		return nivel_conformidad;
	}

	public void setNivel_conformidad(Long nivel_conformidad) {
		this.nivel_conformidad = nivel_conformidad;
	}

	public String getNombre_factura() {
		return nombre_factura;
	}

	public void setNombre_factura(String nombre_factura) {
		this.nombre_factura = nombre_factura;
	}

	public String getNombre_comercial() {
		return nombre_comercial;
	}

	public void setNombre_comercial(String nombre_comercial) {
		this.nombre_comercial = nombre_comercial;
	}

	public String getCodigo_alterno() {
		return codigo_alterno;
	}

	public void setCodigo_alterno(String codigo_alterno) {
		this.codigo_alterno = codigo_alterno;
	}

	public String getAudit_usuario_ingreso() {
		return audit_usuario_ingreso;
	}

	public void setAudit_usuario_ingreso(String audit_usuario_ingreso) {
		this.audit_usuario_ingreso = audit_usuario_ingreso;
	}

	public String getAudit_usuario_modificacion() {
		return audit_usuario_modificacion;
	}

	public void setAudit_usuario_modificacion(String audit_usuario_modificacion) {
		this.audit_usuario_modificacion = audit_usuario_modificacion;
	}

	public String getAudit_terminal_ingreso() {
		return audit_terminal_ingreso;
	}

	public void setAudit_terminal_ingreso(String audit_terminal_ingreso) {
		this.audit_terminal_ingreso = audit_terminal_ingreso;
	}

	public String getAudit_terminal_modificacion() {
		return audit_terminal_modificacion;
	}

	public void setAudit_terminal_modificacion(String audit_terminal_modificacion) {
		this.audit_terminal_modificacion = audit_terminal_modificacion;
	}

	public Date getAudit_fecha_ingreso() {
		return audit_fecha_ingreso;
	}

	public void setAudit_fecha_ingreso(Date audit_fecha_ingreso) {
		this.audit_fecha_ingreso = audit_fecha_ingreso;
	}

	public Date getAudit_fecha_modificacion() {
		return audit_fecha_modificacion;
	}

	public void setAudit_fecha_modificacion(Date audit_fecha_modificacion) {
		this.audit_fecha_modificacion = audit_fecha_modificacion;
	}

	public String getAudit_servidor_ingreso() {
		return audit_servidor_ingreso;
	}

	public void setAudit_servidor_ingreso(String audit_servidor_ingreso) {
		this.audit_servidor_ingreso = audit_servidor_ingreso;
	}

	public String getAudit_servidor_modificacion() {
		return audit_servidor_modificacion;
	}

	public void setAudit_servidor_modificacion(String audit_servidor_modificacion) {
		this.audit_servidor_modificacion = audit_servidor_modificacion;
	}

	public Date getFecha_ultima_actualizacion() {
		return fecha_ultima_actualizacion;
	}

	public void setFecha_ultima_actualizacion(Date fecha_ultima_actualizacion) {
		this.fecha_ultima_actualizacion = fecha_ultima_actualizacion;
	}
	    
}
