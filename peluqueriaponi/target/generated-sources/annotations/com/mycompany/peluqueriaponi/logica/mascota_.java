package com.mycompany.peluqueriaponi.logica;

import com.mycompany.peluqueriaponi.logica.dueño;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2024-05-01T08:24:52", comments="EclipseLink-2.7.9.v20210604-rNA")
@StaticMetamodel(mascota.class)
public class mascota_ { 

    public static volatile SingularAttribute<mascota, String> raza;
    public static volatile SingularAttribute<mascota, String> alergico;
    public static volatile SingularAttribute<mascota, String> opservaciones;
    public static volatile SingularAttribute<mascota, Integer> num_liente;
    public static volatile SingularAttribute<mascota, String> atencion_especial;
    public static volatile SingularAttribute<mascota, String> nombre;
    public static volatile SingularAttribute<mascota, dueño> undueño;

}