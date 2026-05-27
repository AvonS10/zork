package io.muzoo.ssc;

import java.util.List;
import java.util.Optional;

public interface Named {
    String getName();

    default boolean matches(String query){
        return query != null && getName().equalsIgnoreCase(query.trim());
    }

    static <T extends Named> Optional<T> find(List<T> things, String query){
        for (T t : things){
            if (t.matches(query)){
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }
}
