package cn.hamm.spms.module.open;

import cn.hamm.spms.module.open.app.OpenAppService;
import cn.hamm.spms.module.open.notify.NotifyService;
import cn.hamm.spms.module.open.oauth.OauthService;
import cn.hamm.spms.module.open.thirdlogin.UserThirdLoginService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * <h1>开放模块服务聚合</h1>
 *
 * @author Hamm.cn
 */
@Component
public class OpenServices {
    @Getter
    private static volatile OpenAppService openAppService;

    @Getter
    private static volatile NotifyService notifyService;

    @Getter
    private static volatile OauthService oauthService;

    @Getter
    private static volatile UserThirdLoginService userThirdLoginService;

    @Autowired
    private void initService(
            OpenAppService openAppService,
            NotifyService notifyService,
            OauthService oauthService,
            UserThirdLoginService userThirdLoginService
    ) {
        OpenServices.openAppService = openAppService;
        OpenServices.notifyService = notifyService;
        OpenServices.oauthService = oauthService;
        OpenServices.userThirdLoginService = userThirdLoginService;
    }
}
