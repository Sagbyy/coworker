package fr.esgi.coworkers.member.application.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMemberRequest(
        @NotBlank(message = "{member.fullname.notblank}")
        @Size(min = 2, max = 100, message = "{member.fullname.size}")
        String fullName,

        @NotBlank(message = "{member.email.notblank}")
        @Email(message = "{member.email.invalid}")
        String email
) {
}
