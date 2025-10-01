;; This Source Code Form is subject to the terms of the Mozilla Public
;; License, v. 2.0. If a copy of the MPL was not distributed with this
;; file, You can obtain one at http://mozilla.org/MPL/2.0/.
;;
;; Copyright (c) KALEIDOS INC

(ns app.main.ui.dashboard.experiments
  (:require-macros [app.main.style :as stl])
  (:require
   [app.util.dom :as dom]
   [app.util.i18n :as i18n :refer [tr]]
   [app.util.keyboard :as kbd]
   [rumext.v2 :as mf]))

(mf/defc header*
  {::mf/props :obj
   ::mf/private true}
  [{:keys [team]}]
  [:header {:class (stl/css :dashboard-header) :data-testid "experiments-header"}
   [:div {:class (stl/css :dashboard-title)}
    [:h1 (tr "labels.experiments")]]
   [:div {:class (stl/css :dashboard-header-actions)}]])

(mf/defc experiments-page*
  {::mf/props :obj}
  [{:keys [team project]}]
  [:*
   [:> header* {:team team}]
   [:section {:class (stl/css :dashboard-container :no-bg)}
    [:div {:style {:padding "2rem" :text-align "center"}}
     [:div {:style {:font-size "3rem"}} "🧪"]
     [:h2 {:style {:margin "1rem 0"}} (tr "dashboard.experiments.coming-soon")]
     [:p {:style {:color "#666"}} 
      (tr "dashboard.experiments.placeholder-text")]]]])