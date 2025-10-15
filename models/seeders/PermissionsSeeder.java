package dev.sule.template.models.seeders;

import dev.sule.template.models.entities.authorization.Permission;
import dev.sule.template.models.enums.definitions.StatusEnum;
import dev.sule.template.repositories.authorization.PermissionRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@AllArgsConstructor
@Component
@Order(1)
public class PermissionsSeeder implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    @Override
    public void run(String... args) throws Exception {
        List<String> permissions = Arrays.asList(
                "Create Roles, roles",
                "View Roles, roles",
                "View Role Details, roles",
                "Update Roles, roles",
                "View Permissions, roles",

                "Create Users,users",
                "View Users,users",
                "View User Details,users",
                "Update User KYC,users",
                "Update User Status,users",
                "Update User Roles,users",


                "Create Invoices, invoices",
                "View Invoices, invoices",
                "View Invoice Details, invoices",
                "Update Invoices, invoices",
                "Update Invoice Status, invoices",
                "Download Invoice, invoices",

                "Create Payments, payments",
                "View Payments, payments",
                "View Payment Details, payments",
                "Update Payments, payments",
                "Update Payment Status, payments",



                "Payments, menu",
                "Invoices, menu",
                "User Management, menu",
                "Settings, menu"
        );

        for (String permissionName : permissions) {
            String[] permissionItems = permissionName.split(",");
            permissionRepository.findByNameAndGroupName(permissionItems[0], permissionItems[1])
                    .ifPresentOrElse(
                            permission -> {
                                permission.setStatus(StatusEnum.ACTIVE);
                                permissionRepository.save(permission);
                            },
                            () -> {
                                Permission permission = Permission.builder()
                                        .name(permissionItems[0])
                                        .groupName(permissionItems[1])
                                        .status(StatusEnum.ACTIVE)
                                        .build();
                                permissionRepository.save(permission);
                            }
                    );
        }
    }
}
