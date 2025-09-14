(ns mindful.pages.home
  (:require
   [mindful.components.issue-card :refer [issue-card]]
   [mindful.utils.response :refer [->page-response]]))

;; Slack-like layout with left side menu bar, workspace list, and main view
(defn- -home-page [_req]
  [:div {:style {:display        "flex"
                 :height         "100vh"
                 :width          "100vw"
                 :justify-content "center"
                 :align-items    "center"}}
   (issue-card {:issue-id "PRD-2951"
                :title "[Agent] panic: PostMessage failed ; is the messages queue full?"
                :description "Agent experiencing message queue issues"
                :status :todo
                :priority :high
                :tags [{:type :agent :label "Agent"}
                       {:type :bug :label "Bug"}]
                :assignee "에이전트 안정화"})])

(defn home-page [_req]
  (->page-response (-home-page _req)))

