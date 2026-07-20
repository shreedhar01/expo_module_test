export type MyModule = {
  hello(name: string): string;
};

export type AnotherModule = {
  add(a: number, b: number): number;
  nativeAdd(a: number, b: number): number;
};