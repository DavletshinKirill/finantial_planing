package dev.davletshin.eventhandler.handler.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dev.davletshin.eventhandler.domain.event.CategoryEvent;
import dev.davletshin.eventhandler.domain.model.Category;
import dev.davletshin.eventhandler.handler.EventHandler;
import dev.davletshin.eventhandler.service.impl.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component("CATEGORY_EVENT")
@RequiredArgsConstructor
public class CategoryEventHandler implements EventHandler {

    private final CategoryService categoryService;
    private final Gson gson;

    @Override
    public void createAndUpdate(JsonObject object, Acknowledgment acknowledgment) {
        Category category = parseCategory(object);
        categoryService.createAndUpdate(category);
        acknowledgment.acknowledge();
    }

    @Override
    public void delete(JsonObject object, Acknowledgment acknowledgment) {
        Category category = parseCategory(object);
        categoryService.delete(category);
        acknowledgment.acknowledge();
    }

    private Category parseCategory(JsonObject object)
    {
        CategoryEvent event = gson.fromJson(
                object,
                CategoryEvent.class
        );

        return gson.fromJson(
                event.getPayload().toString(),
                Category.class
        );
    }
}
