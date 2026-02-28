package org.lqs.ai.robot.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.lqs.ai.robot.exception.BaseExceptionInterface;

@Getter
@AllArgsConstructor
public enum ResponseCodeEnum implements BaseExceptionInterface {

    // ----------- 通用异常状态码 -----------
    SYSTEM_ERROR("10000", "出错啦，后台小哥正在努力修复中..."),
    PARAM_NOT_VALID("10001", "参数错误"),


    // ----------- 业务异常状态码 -----------
    CHAT_NOT_EXISTED("20000", "此对话不存在"),
    // TODO 待填充
    ;

    // 异常码
    private String errorCode;
    // 错误信息
    private String errorMessage;

}