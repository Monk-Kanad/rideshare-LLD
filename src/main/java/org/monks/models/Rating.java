package org.monks.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Rating {

    private final String id;
    private final Ride ride;
    private final User fromUser;
    private final User toUser;
    private final RatingEnum stars;
    private final String comment;

}
