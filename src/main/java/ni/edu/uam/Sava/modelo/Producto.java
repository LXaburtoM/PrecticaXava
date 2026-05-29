package ni.edu.uam.Sava.modelo;
import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

public class Producto {
    @Id @Column(length=9)
    int numero;

    @Column(length=50) @Required
    String descripcion;

}
