package br.edu.fametro.cadastro_produtos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProdutoRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @NotBlank(message = "A categoria é obrigatória")
        String categoria,

        @NotNull(message = "O preço unitário é obrigatório")
        @DecimalMin(value = "0.0", inclusive = false, message = "O preço unitário deve ser maior que zero")
        BigDecimal precoUnitario,

        @NotNull(message = "A quantidade em estoque é obrigatória")
        @Min(value = 0, message = "A quantidade em estoque deve ser igual ou superior a zero")
        Integer quantidadeEstoque
) {}