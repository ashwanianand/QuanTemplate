package com.energygamessolver;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode


/**
 * @param id
 * @param name
 * @see Solver
 * description: This class is used to solve the energy games
 * @since   1.0
 */
public class Solver {
    private Long id;
    private String name;

}