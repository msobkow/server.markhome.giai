// Description: Java 25 edit object instance implementation for Secure TableInfo.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.secure.secureobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public class SecureTableInfoEditObj
	implements ISecureTableInfoEditObj
{
	protected ISecureTableInfoObj orig;
	protected ISecureTableInfo rec;
	protected ISecureTableInfoObj optionalParentSuperRef;
	protected List<ISecureTableInfoObj> optionalChildrenSubRefs;

	public SecureTableInfoEditObj( ISecureTableInfoObj argOrig ) {
		orig = argOrig;
		getRec();
		ISecureTableInfo origRec = orig.getRec();
		rec.set( origRec );
		optionalParentSuperRef = null;
	}

	@Override
	public int getClassCode() {
		return( ((ISecureSchemaObj)orig.getSchema()).getTableInfoTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "TableInfo" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredTableName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ISecureClusterObj ) {
					break;
				}
				else if( container instanceof ISecureTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof ISecureClusterObj ) {
					break;
				}
				else if( container instanceof ISecureTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public ISecureTableInfoObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		ISecureTableInfoObj retobj = getSchema().getTableInfoTableObj().realiseTableInfo( (ISecureTableInfoObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsTableInfo().forget();
	}

	@Override
	public ISecureTableInfoObj read() {
		ISecureTableInfoObj retval = getOrigAsTableInfo().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public ISecureTableInfoObj read( boolean forceRead ) {
		ISecureTableInfoObj retval = getOrigAsTableInfo().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public ISecureTableInfoObj create() {
		copyRecToOrig();
		ISecureTableInfoObj retobj = ((ISecureSchemaObj)getOrigAsTableInfo().getSchema()).getTableInfoTableObj().createTableInfo( getOrigAsTableInfo() );
		if( retobj == getOrigAsTableInfo() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public SecureTableInfoEditObj update() {
		getSchema().getTableInfoTableObj().updateTableInfo( (ISecureTableInfoObj)this );
		return( null );
	}

	@Override
	public SecureTableInfoEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getTableInfoTableObj().deleteTableInfo( getOrigAsTableInfo() );
		return( null );
	}

	@Override
	public ISecureTableInfoTableObj getTableInfoTable() {
		return( orig.getSchema().getTableInfoTableObj() );
	}

	@Override
	public ISecureTableInfoEditObj getEdit() {
		return( (ISecureTableInfoEditObj)this );
	}

	@Override
	public ISecureTableInfoEditObj getEditAsTableInfo() {
		return( (ISecureTableInfoEditObj)this );
	}

	@Override
	public ISecureTableInfoEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public ISecureTableInfoObj getOrig() {
		return( orig );
	}

	@Override
	public ISecureTableInfoObj getOrigAsTableInfo() {
		return( (ISecureTableInfoObj)orig );
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public ISecureTableInfo getRec() {
		if( rec == null ) {
			rec = getOrigAsTableInfo().getSchema().getSecureBackingStore().getSecureFactory().getFactoryTableInfo().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( ISecureTableInfo value ) {
		if( rec != value ) {
			rec = value;
			optionalParentSuperRef = null;
		}
	}

	@Override
	public ISecureTableInfo getTableInfoRec() {
		return( (ISecureTableInfo)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public int getRequiredTableInfoId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredTableInfoId(int value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public String getRequiredSchemaName() {
		return( getTableInfoRec().getRequiredSchemaName() );
	}

	@Override
	public void setRequiredSchemaName( String value ) {
		if( getTableInfoRec().getRequiredSchemaName() != value ) {
			getTableInfoRec().setRequiredSchemaName( value );
		}
	}

	@Override
	public String getRequiredTableName() {
		return( getTableInfoRec().getRequiredTableName() );
	}

	@Override
	public void setRequiredTableName( String value ) {
		if( getTableInfoRec().getRequiredTableName() != value ) {
			getTableInfoRec().setRequiredTableName( value );
			optionalParentSuperRef = null;
			optionalChildrenSubRefs = null;
		}
	}

	@Override
	public String getOptionalSuperName() {
		return( getTableInfoRec().getOptionalSuperName() );
	}

	@Override
	public int getRequiredBackingClassCode() {
		return( getTableInfoRec().getRequiredBackingClassCode() );
	}

	@Override
	public void setRequiredBackingClassCode( int value ) {
		if( getTableInfoRec().getRequiredBackingClassCode() != value ) {
			getTableInfoRec().setRequiredBackingClassCode( value );
		}
	}

	@Override
	public int getRequiredRuntimeClassCode() {
		return( getTableInfoRec().getRequiredRuntimeClassCode() );
	}

	@Override
	public void setRequiredRuntimeClassCode( int value ) {
		if( getTableInfoRec().getRequiredRuntimeClassCode() != value ) {
			getTableInfoRec().setRequiredRuntimeClassCode( value );
		}
	}

	@Override
	public boolean getRequiredHasHistory() {
		return( getTableInfoRec().getRequiredHasHistory() );
	}

	@Override
	public void setRequiredHasHistory( boolean value ) {
		if( getTableInfoRec().getRequiredHasHistory() != value ) {
			getTableInfoRec().setRequiredHasHistory( value );
		}
	}

	@Override
	public boolean getRequiredIsMutable() {
		return( getTableInfoRec().getRequiredIsMutable() );
	}

	@Override
	public void setRequiredIsMutable( boolean value ) {
		if( getTableInfoRec().getRequiredIsMutable() != value ) {
			getTableInfoRec().setRequiredIsMutable( value );
		}
	}

	@Override
	public String getRequiredSecScopeName() {
		return( getTableInfoRec().getRequiredSecScopeName() );
	}

	@Override
	public void setRequiredSecScopeName( String value ) {
		if( getTableInfoRec().getRequiredSecScopeName() != value ) {
			getTableInfoRec().setRequiredSecScopeName( value );
		}
	}

	@Override
	public String getRequiredCodeVis() {
		return( getTableInfoRec().getRequiredCodeVis() );
	}

	@Override
	public void setRequiredCodeVis( String value ) {
		if( getTableInfoRec().getRequiredCodeVis() != value ) {
			getTableInfoRec().setRequiredCodeVis( value );
		}
	}

	@Override
	public ISecureTableInfoObj getOptionalParentSuperRef() {
		return( getOptionalParentSuperRef( false ) );
	}

	@Override
	public ISecureTableInfoObj getOptionalParentSuperRef( boolean forceRead ) {
		if( forceRead || ( optionalParentSuperRef == null ) ) {
			boolean anyMissing = false;
			if( getTableInfoRec().getOptionalSuperName() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ISecureTableInfoObj obj = ((ISecureSchemaObj)getOrigAsTableInfo().getSchema()).getTableInfoTableObj().readTableInfoByTableNameIdx( getTableInfoRec().getOptionalSuperName() );
				optionalParentSuperRef = obj;
			}
		}
		return( optionalParentSuperRef );
	}

	@Override
	public void setOptionalParentSuperRef( ISecureTableInfoObj value ) {
		if( rec == null ) {
			getTableInfoRec();
		}
		if( value != null ) {
			optionalParentSuperRef = value;
			getTableInfoRec().setOptionalParentSuperRef(value.getTableInfoRec());
		}
		else {
			optionalParentSuperRef = null;
			getTableInfoRec().setOptionalParentSuperRef((ISecureTableInfo)null);
		}
		optionalParentSuperRef = value;
	}

	@Override
	public List<ISecureTableInfoObj> getOptionalChildrenSubRefs() {
		List<ISecureTableInfoObj> retval;
		retval = ((ISecureSchemaObj)getSchema()).getTableInfoTableObj().readTableInfoBySuperNameIdx( getTableInfoRec().getRequiredTableName(),
			false );
		return( retval );
	}

	@Override
	public List<ISecureTableInfoObj> getOptionalChildrenSubRefs( boolean forceRead ) {
		List<ISecureTableInfoObj> retval;
		retval = ((ISecureSchemaObj)getSchema()).getTableInfoTableObj().readTableInfoBySuperNameIdx( getTableInfoRec().getRequiredTableName(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}

	@Override
	public void copyRecToOrig() {
		ISecureTableInfo origRec = getOrigAsTableInfo().getTableInfoRec();
		ISecureTableInfo myRec = getTableInfoRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		ISecureTableInfo origRec = getOrigAsTableInfo().getTableInfoRec();
		ISecureTableInfo myRec = getTableInfoRec();
		myRec.set( origRec );
	}
}
