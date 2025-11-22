package thiagosbarros.micro.pedidos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import thiagosbarros.micro.pedidos.client.representation.ClienteRepresentation;
import thiagosbarros.micro.pedidos.enums.StatusPedido;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Long id;

    @Column(name = "codigo_cliente", nullable = false)
    private Long idCliente;

    @Column(name = "data_pedido", nullable = false)
    private LocalDateTime dataPedido = LocalDateTime.now();

    @Column(name = "chave_pagamento")
    private String chavePagamento;

    @Column(name = "observacoes")
    private String observacoes;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    @Column(name = "total", precision = 16, scale = 2 )
    private BigDecimal total;

    //@Column(name = "codigo_rastreio")
    private String codigoRastreio;

    private String url_nf;

    @OneToMany(mappedBy = "codigoPedido", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<ItemPedido> itens = new ArrayList<>();

    @Transient
    private DadosPagamento dadosPagamento;

    @Transient
    private ClienteRepresentation dadosCliente;


}
