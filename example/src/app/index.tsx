import MyModule, { AnotherModule } from "my-module";
import { StyleSheet, Text, View } from "react-native";

export default function Index() {
  const sum = AnotherModule.add(2, 3);
  // RN -> Kotlin -> C++ 
  const nativeSum = AnotherModule.nativeAdd(2, 3);

  return (
    <View style={styles.container}>
      <Text>{MyModule.hello("shreedhar kala")}</Text>
      <Text>AnotherModule.add(2, 3) = {sum} (Kotlin)</Text>
      <Text>AnotherModule.nativeAdd(2, 3) = {nativeSum} (C++)</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: "center",
    justifyContent: "center",
  },
});
