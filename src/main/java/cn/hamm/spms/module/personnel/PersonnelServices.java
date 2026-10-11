package cn.hamm.spms.module.personnel;

import cn.hamm.spms.module.personnel.department.DepartmentService;
import cn.hamm.spms.module.personnel.role.RoleMenuLinkService;
import cn.hamm.spms.module.personnel.role.RolePermissionLinkService;
import cn.hamm.spms.module.personnel.role.RoleService;
import cn.hamm.spms.module.personnel.user.UserRoleLinkService;
import cn.hamm.spms.module.personnel.user.UserService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>人事模块服务聚合</h1>
 *
 * @author Hamm.cn
 * @apiNote 跨模块取本模块服务统一走这里，不要直接 {@code @Autowired}，避免循环依赖
 */
@Component
public class PersonnelServices {

    @Getter
    private static volatile DepartmentService departmentService;

    @Getter
    private static volatile UserService userService;

    @Getter
    private static volatile RoleService roleService;

    @Getter
    private static volatile RoleMenuLinkService roleMenuLinkService;

    @Getter
    private static volatile RolePermissionLinkService rolePermissionLinkService;

    @Getter
    private static volatile UserRoleLinkService userRoleLinkService;

    @Autowired
    private void initService(
            DepartmentService departmentService,
            UserService userService,
            RoleService roleService,
            RoleMenuLinkService roleMenuLinkService,
            RolePermissionLinkService rolePermissionLinkService,
            UserRoleLinkService userRoleLinkService
    ) {
        PersonnelServices.departmentService = departmentService;
        PersonnelServices.userService = userService;
        PersonnelServices.roleService = roleService;
        PersonnelServices.roleMenuLinkService = roleMenuLinkService;
        PersonnelServices.rolePermissionLinkService = rolePermissionLinkService;
        PersonnelServices.userRoleLinkService = userRoleLinkService;
    }
}
