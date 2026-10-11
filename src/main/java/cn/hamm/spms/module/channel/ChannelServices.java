package cn.hamm.spms.module.channel;

import cn.hamm.spms.module.channel.customer.CustomerService;
import cn.hamm.spms.module.channel.purchase.PurchaseService;
import cn.hamm.spms.module.channel.purchase.detail.PurchaseDetailService;
import cn.hamm.spms.module.channel.purchaseprice.PurchasePriceService;
import cn.hamm.spms.module.channel.sale.SaleService;
import cn.hamm.spms.module.channel.sale.detail.SaleDetailService;
import cn.hamm.spms.module.channel.saleprice.SalePriceService;
import cn.hamm.spms.module.channel.supplier.SupplierService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>渠道模块服务聚合</h1>
 *
 * @author Hamm.cn
 */
@Component
public class ChannelServices {
    @Getter
    private static volatile CustomerService customerService;

    @Getter
    private static volatile PurchaseService purchaseService;

    @Getter
    private static volatile PurchaseDetailService purchaseDetailService;

    @Getter
    private static volatile PurchasePriceService purchasePriceService;

    @Getter
    private static volatile SaleService saleService;

    @Getter
    private static volatile SaleDetailService saleDetailService;

    @Getter
    private static volatile SalePriceService salePriceService;

    @Getter
    private static volatile SupplierService supplierService;

    @Autowired
    private void initService(
            CustomerService customerService,
            PurchaseService purchaseService,
            PurchaseDetailService purchaseDetailService,
            PurchasePriceService purchasePriceService,
            SaleService saleService,
            SaleDetailService saleDetailService,
            SalePriceService salePriceService,
            SupplierService supplierService
    ) {
        ChannelServices.customerService = customerService;
        ChannelServices.purchaseService = purchaseService;
        ChannelServices.purchaseDetailService = purchaseDetailService;
        ChannelServices.purchasePriceService = purchasePriceService;
        ChannelServices.saleService = saleService;
        ChannelServices.saleDetailService = saleDetailService;
        ChannelServices.salePriceService = salePriceService;
        ChannelServices.supplierService = supplierService;
    }
}
