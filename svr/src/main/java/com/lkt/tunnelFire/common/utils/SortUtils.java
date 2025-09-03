package com.lkt.tunnelFire.common.utils;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanComparator;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.ComparatorUtils;
import org.apache.commons.collections4.comparators.ComparableComparator;
import org.apache.commons.collections4.comparators.ComparatorChain;
import org.apache.commons.collections4.comparators.NullComparator;
import org.springframework.util.StringUtils;

public class SortUtils {
    /**
     * beanのある属性によってソートする場合
     * @param list
     * @param filedName
     * @param ascFlag
     */
    @SuppressWarnings("unchecked")
    public static void sort(List list, String filedName, boolean ascFlag) {

        if (CollectionUtils.isEmpty(list) || StringUtils.isEmpty(filedName)) {
            return;
        }
        Comparator<?> cmp = ComparableComparator.INSTANCE;
        cmp = ComparatorUtils.nullLowComparator(cmp);
        // 降順の場合
        if (ascFlag) {
            Collections.sort(list, new BeanComparator(filedName, cmp));
        } else {

//            cmp = ComparatorUtils.reversedComparator(cmp);
            Collections.sort(list, new BeanComparator(filedName, cmp));
            Collections.reverse(list);
        }

    }

    /**
     * beanのある属性によってソートする場合
     * @param beans
     * @param sortParam
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static void sortExecute(List<?> beans, Map<String, String> sortParam) {

        // 検索結果リスト対象またはソースパラメータ対象がNULLである場合
        if (beans.size() == 0 || sortParam.keySet().size() == 0) {
            // 処理終了
            return;
        }

        // 検索結果リスト対象またはソースパラメータ対象のサイズがゼロ件の場合
        if (beans.isEmpty() || sortParam.isEmpty()) {
            // 処理終了
            return;
        }
        ComparatorChain comparator = new ComparatorChain();
        boolean sortMethod = false;
        for (String itemName : sortParam.keySet()) {
            sortMethod = false;
            if ("desc".equals(sortParam.get(itemName))) {
                sortMethod = true;
            }
            comparator.addComparator(new BeanComparator(itemName, new NullComparator()), sortMethod);
        }
        Collections.sort(beans, comparator);
    }
}
