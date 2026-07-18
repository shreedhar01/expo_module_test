import { requireNativeModule } from 'expo';
import { 
    AnotherModule as TAnotherModule, 
    MyModule as TMyModule 
} from './types';

const MyModule = requireNativeModule<TMyModule>("MyModule")
export const AnotherModule = requireNativeModule<TAnotherModule>("AnotherModule")

export default MyModule