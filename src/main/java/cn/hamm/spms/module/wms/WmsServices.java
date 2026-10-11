package cn.hamm.spms.module.wms;

import cn.hamm.spms.module.wms.input.InputService;
import cn.hamm.spms.module.wms.input.detail.InputDetailService;
import cn.hamm.spms.module.wms.inventory.InventoryService;
import cn.hamm.spms.module.wms.move.MoveService;
import cn.hamm.spms.module.wms.move.detail.MoveDetailService;
import cn.hamm.spms.module.wms.output.OutputService;
import cn.hamm.spms.module.wms.output.detail.OutputDetailService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>仓储模块服务聚合</h1>
 *
 * @author Hamm.cn
 * @apiNote 字段声明为 {@code static volatile}：它们由容器启动线程写入、由业务线程读取，
 * 不加 volatile 时缺少 happens-before 边，工作线程可能读到 null 并在移动库存的路径上抛空指针
 */
@Component
public class WmsServices {
    @Getter
    private static volatile InputService inputService;

    @Getter
    private static volatile InputDetailService inputDetailService;

    @Getter
    private static volatile InventoryService inventoryService;

    @Getter
    private static volatile MoveService moveService;

    @Getter
    private static volatile MoveDetailService moveDetailService;

    @Getter
    private static volatile OutputService outputService;

    @Getter
    private static volatile OutputDetailService outputDetailService;

    @Autowired
    private void initService(
            InputService inputService,
            InputDetailService inputDetailService,
            InventoryService inventoryService,
            MoveService moveService,
            MoveDetailService moveDetailService,
            OutputService outputService,
            OutputDetailService outputDetailService
    ) {
        WmsServices.inputService = inputService;
        WmsServices.inputDetailService = inputDetailService;
        WmsServices.inventoryService = inventoryService;
        WmsServices.moveService = moveService;
        WmsServices.moveDetailService = moveDetailService;
        WmsServices.outputService = outputService;
        WmsServices.outputDetailService = outputDetailService;
    }
}
