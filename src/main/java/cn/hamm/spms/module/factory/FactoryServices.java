package cn.hamm.spms.module.factory;

import cn.hamm.spms.module.factory.storage.StorageService;
import cn.hamm.spms.module.factory.structure.StructureService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>生产模块服务聚合</h1>
 *
 * @author Hamm.cn
 */
@Component
public class FactoryServices {

    @Getter
    private static volatile StorageService storageService;

    @Getter
    private static volatile StructureService structureService;

    @Autowired
    private void initService(
            StorageService storageService,
            StructureService structureService
    ) {
        FactoryServices.storageService = storageService;
        FactoryServices.structureService = structureService;
    }
}
