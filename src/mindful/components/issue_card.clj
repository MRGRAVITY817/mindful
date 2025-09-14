(ns mindful.components.issue-card)

(defn issue-card [{:keys [issue-id title description status priority tags assignee]}]
  [:div.issue-card
   [:div.issue-card__header
    [:div.issue-card__status {:class (str "status--" (name (or status :todo)))}]
    (when priority
      [:div.issue-card__priority {:class (str "priority--" (name priority))}])
    (when issue-id
      [:div.issue-card__id issue-id])]
   
   [:div.issue-card__content
    [:h3.issue-card__title title]
    (when description
      [:p.issue-card__description description])]
   
   (when (or tags assignee)
     [:div.issue-card__footer
      (when tags
        [:div.issue-card__tags
         (for [tag tags]
           [:span.issue-card__tag {:key tag :class (str "tag--" (name (:type tag)))} 
            (:label tag)])])
      (when assignee
        [:div.issue-card__assignee assignee])])])
