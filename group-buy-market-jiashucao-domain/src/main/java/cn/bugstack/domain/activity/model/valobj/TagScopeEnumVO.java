package cn.bugstack.domain.activity.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * File Name   : null.java
 * Project Name: group-buy-market-jiashucao
 * Created Time: 2026-12-22 15:23:30
 * Author      : Jiashu Cao
 * Description : TODO
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum TagScopeEnumVO {


    VISIBLE(true, false, "是否可看见拼团"),
    ENABLE(true, false, "是否可参与拼团");


    private Boolean allow;
    private Boolean refuse;
    private String desc;

}
