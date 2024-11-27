package fr.univ_lyon1.info.m1.microblog.model;

/**
 * Interface that defines a method to create an instance of a ScoreStrategy.
 */
public interface ScoreStrategyFactoryIF {
    /**
     * Create and return an instance of the strategy specified by name.
     * @param strategy the strategy to create in String.
     * @return the instance create.
     */
    ScoreStrategy createStrategy(String strategy);
}
