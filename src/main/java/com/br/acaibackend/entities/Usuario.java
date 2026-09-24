package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tb_user")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class Usuario extends EntidadeBase<Long> {
    @Column(unique = true)
    private UUID keycloakUserId;
}
