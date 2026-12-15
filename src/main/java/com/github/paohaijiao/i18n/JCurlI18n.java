/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Copyright (c) [2025-2099] Martin (goudingcheng@gmail.com)
 */
package com.github.paohaijiao.i18n;

/**
 * jquick-curl 消息国际化统一入口（单一资源包）。
 */
public final class JCurlI18n {

    /**
     * 项目专属消息资源包基名（classpath 下 i18n/jquick-curl-messages*.properties）
     */
    public static final String BUNDLE_NAME = "i18n/jquick-curl-messages";

    private JCurlI18n() {

    }

    /**
     * 取消息（无参数）
     */
    public static String get(String key) {
        return I18nUtils.getMessage(BUNDLE_NAME, key);
    }

    /**
     *  取消息并使用 MessageFormat 填充占位符
     */
    public static String get(String key, Object... args) {
        return I18nUtils.getMessage(BUNDLE_NAME, key, args);
    }
}
