## Diagrama de Estados de la Máquina de Café

```mermaid
stateDiagram-v2
    direction LR
    
    [*] --> Apagada
    
    Apagada --> SeleccionandoProducto : encender()

    SeleccionandoProducto --> Pagando
    Pagando --> PreparandoCafe : credito >= valorProducto
    Pagando --> CreditoInsuficiente : credito < valorProducto
    
    PreparandoCafe --> SirviendoCafe : Preparando()
    
    CreditoInsuficiente --> SeleccionandoProducto
    
    SirviendoCafe --> Apagada : Sirviendo()
```
