# Пример: даталогическая модель для задачи «Схема площадок»

## Основные таблицы

- `organizer`
- `venue`
- `venue_layout`
- `layout_object`
- `seat_place`
- `admission_zone`
- `event`
- `price_category`
- `event_sale_target`
- `reservation`
- `reservation_item`
- `object_type_lookup`
- `reservation_status_lookup`

## Ключевые внешние ключи

- `venue.organizer_id -> organizer.organizer_id`
- `venue_layout.venue_id -> venue.venue_id`
- `layout_object.venue_layout_id -> venue_layout.venue_layout_id`
- `layout_object.object_type_code -> object_type_lookup.code`
- `seat_place.layout_object_id -> layout_object.layout_object_id`
- `admission_zone.layout_object_id -> layout_object.layout_object_id`
- `event.venue_id -> venue.venue_id`
- `event_sale_target.event_id -> event.event_id`
- `event_sale_target.layout_object_id -> layout_object.layout_object_id`
- `event_sale_target.price_category_id -> price_category.price_category_id`
- `reservation.event_id -> event.event_id`
- `reservation.status -> reservation_status_lookup.code`
- `reservation_item.reservation_id -> reservation.reservation_id`
- `reservation_item.event_sale_target_id -> event_sale_target.event_sale_target_id`

## Уникальные ограничения

- одна запись `seat_place` должна соответствовать одному объекту схемы;
- одна запись `admission_zone` должна соответствовать одному объекту схемы;
- один объект продажи не должен дублироваться для одного мероприятия;
- одно место не может попасть в две позиции активной брони для одного мероприятия.

## Примеры check-ограничений

- `admission_zone.capacity > 0`
- `event.ends_at > event.starts_at`
- `reservation_item.quantity > 0`

## Почему модель соответствует 3НФ

- справочники вынесены в отдельные таблицы;
- объект схемы отделен от специализированных подтипов `seat_place` и `admission_zone`;
- данные о тарифе и объекте продажи вынесены в отдельную сущность `event_sale_target`;
- состав брони хранится в `reservation_item`, а не в самой таблице `reservation`.
