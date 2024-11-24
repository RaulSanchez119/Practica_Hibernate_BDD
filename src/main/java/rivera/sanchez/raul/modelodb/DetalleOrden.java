package rivera.sanchez.raul.modelodb;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_ordenes")
public class DetalleOrden {
    @EmbeddedId
    private DetalleOrdenId id;

    @MapsId("ordenid")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ordenid", nullable = false)
    private Orden ordenid;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "productoid", nullable = false)
    private Producto productoid;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    public DetalleOrdenId getId() {
        return id;
    }

    public void setId(DetalleOrdenId id) {
        this.id = id;
    }

    public Orden getOrdenid() {
        return ordenid;
    }

    public void setOrdenid(Orden ordenid) {
        this.ordenid = ordenid;
    }

    public Producto getProductoid() {
        return productoid;
    }

    public void setProductoid(Producto productoid) {
        this.productoid = productoid;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

}