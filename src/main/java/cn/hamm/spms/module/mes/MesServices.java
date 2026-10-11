package cn.hamm.spms.module.mes;

import cn.hamm.spms.module.mes.bom.BomService;
import cn.hamm.spms.module.mes.bom.detail.BomDetailService;
import cn.hamm.spms.module.mes.operation.OperationService;
import cn.hamm.spms.module.mes.order.OrderService;
import cn.hamm.spms.module.mes.order.detail.OrderDetailService;
import cn.hamm.spms.module.mes.picking.PickingService;
import cn.hamm.spms.module.mes.picking.detail.PickingDetailService;
import cn.hamm.spms.module.mes.plan.PlanService;
import cn.hamm.spms.module.mes.plan.detail.PlanDetailService;
import cn.hamm.spms.module.mes.routing.RoutingService;
import cn.hamm.spms.module.mes.routing.operation.RoutingOperationService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>生产模块服务聚合</h1>
 *
 * @author Hamm.cn
 */
@Component
public class MesServices {
    @Getter
    private static volatile BomService bomService;

    @Getter
    private static volatile BomDetailService bomDetailService;

    @Getter
    private static volatile OperationService operationService;

    @Getter
    private static volatile OrderService orderService;

    @Getter
    private static volatile OrderDetailService orderDetailService;

    @Getter
    private static volatile PickingService pickingService;

    @Getter
    private static volatile PickingDetailService pickingDetailService;

    @Getter
    private static volatile PlanService planService;

    @Getter
    private static volatile PlanDetailService planDetailService;

    @Getter
    private static volatile RoutingService routingService;

    @Getter
    private static volatile RoutingOperationService routingOperationService;

    @Autowired
    private void initService(
            BomService bomService,
            BomDetailService bomDetailService,
            OperationService operationService,
            OrderService orderService,
            OrderDetailService orderDetailService,
            PickingService pickingService,
            PickingDetailService pickingDetailService,
            PlanService planService,
            PlanDetailService planDetailService,
            RoutingService routingService,
            RoutingOperationService routingOperationService
    ) {
        MesServices.bomService = bomService;
        MesServices.bomDetailService = bomDetailService;
        MesServices.operationService = operationService;
        MesServices.orderService = orderService;
        MesServices.orderDetailService = orderDetailService;
        MesServices.pickingService = pickingService;
        MesServices.pickingDetailService = pickingDetailService;
        MesServices.planService = planService;
        MesServices.planDetailService = planDetailService;
        MesServices.routingService = routingService;
        MesServices.routingOperationService = routingOperationService;
    }
}
