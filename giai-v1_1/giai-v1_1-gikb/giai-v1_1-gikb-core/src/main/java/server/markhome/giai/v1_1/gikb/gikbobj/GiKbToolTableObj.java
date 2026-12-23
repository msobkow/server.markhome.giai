// Description: Java 25 Table Object implementation for Tool.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbToolTableObj
	implements IGiKbToolTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbTool.CLASS_CODE;
	protected static final int backingClassCode = IGiKbTool.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> members;
	private Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> allTool;
	private Map< IGiKbToolByNameIdxKey,
		IGiKbToolObj > indexByNameIdx;
	private Map< IGiKbToolByReplacesIdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolObj > > indexByReplacesIdx;
	public static String TABLE_NAME = "Tool";
	public static String TABLE_DBNAME = "kbtool";

	public GiKbToolTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolObj>();
		allTool = null;
		indexByNameIdx = null;
		indexByReplacesIdx = null;
	}

	public GiKbToolTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolObj>();
		allTool = null;
		indexByNameIdx = null;
		indexByReplacesIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbToolTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbToolTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allTool = null;
		indexByNameIdx = null;
		indexByReplacesIdx = null;
		List<IGiKbToolObj> toForget = new LinkedList<IGiKbToolObj>();
		IGiKbToolObj cur = null;
		Iterator<IGiKbToolObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbToolObj.
	 */
	@Override
	public IGiKbToolObj newInstance() {
		IGiKbToolObj inst = new GiKbToolObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbToolObj.
	 */
	@Override
	public IGiKbToolEditObj newEditInstance( IGiKbToolObj orig ) {
		IGiKbToolEditObj edit = new GiKbToolEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbToolObj constructByClassCode( int backingClassCode ) {
		IGiKbToolObj obj = null;
		if( backingClassCode == IGiKbTool.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getToolTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbToolObj realiseTool( IGiKbToolObj Obj ) {
		IGiKbToolObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbToolObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbToolObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				IGiKbToolByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			if( indexByReplacesIdx != null ) {
				IGiKbToolByReplacesIdxKey keyReplacesIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
				keyReplacesIdx.setOptionalReplacesId( keepObj.getOptionalReplacesId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolObj > mapReplacesIdx = indexByReplacesIdx.get( keyReplacesIdx );
				if( mapReplacesIdx != null ) {
					mapReplacesIdx.remove( keepObj.getPKey() );
					if( mapReplacesIdx.size() <= 0 ) {
						indexByReplacesIdx.remove( keyReplacesIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				IGiKbToolByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByReplacesIdx != null ) {
				IGiKbToolByReplacesIdxKey keyReplacesIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
				keyReplacesIdx.setOptionalReplacesId( keepObj.getOptionalReplacesId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolObj > mapReplacesIdx = indexByReplacesIdx.get( keyReplacesIdx );
				if( mapReplacesIdx != null ) {
					mapReplacesIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allTool != null ) {
				allTool.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTool != null ) {
				allTool.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				IGiKbToolByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByReplacesIdx != null ) {
				IGiKbToolByReplacesIdxKey keyReplacesIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
				keyReplacesIdx.setOptionalReplacesId( keepObj.getOptionalReplacesId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolObj > mapReplacesIdx = indexByReplacesIdx.get( keyReplacesIdx );
				if( mapReplacesIdx != null ) {
					mapReplacesIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbToolObj createTool( IGiKbToolObj Obj ) {
		IGiKbToolObj obj = Obj;
		IGiKbTool rec = obj.getToolRec();
		schema.getGiKbBackingStore().getTableTool().createTool(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbToolObj readTool( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTool( pkey, false ) );
	}

	@Override
	public IGiKbToolObj readTool( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IGiKbToolObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbTool readRec = schema.getGiKbBackingStore().getTableTool().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getToolTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbToolObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbToolObj readCachedTool( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTool( IGiKbToolObj obj )
	{
		final String S_ProcName = "GiKbToolTableObj.reallyDeepDisposeTool() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbToolObj existing = readCachedTool( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbToolByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		IGiKbToolByReplacesIdxKey keyReplacesIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}

		if( indexByReplacesIdx != null ) {
			if( indexByReplacesIdx.containsKey( keyReplacesIdx ) ) {
				indexByReplacesIdx.get( keyReplacesIdx ).remove( pkey );
				if( indexByReplacesIdx.get( keyReplacesIdx ).size() <= 0 ) {
					indexByReplacesIdx.remove( keyReplacesIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeTool( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolObj obj = readCachedTool( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbToolObj lockTool( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolObj locked = null;
		IGiKbTool lockRec = schema.getGiKbBackingStore().getTableTool().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getToolTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbToolObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTool", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbToolObj> readAllTool() {
		return( readAllTool( false ) );
	}

	@Override
	public List<IGiKbToolObj> readAllTool( boolean forceRead ) {
		final String S_ProcName = "readAllTool";
		if( ( allTool == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> map = new HashMap<$implCommaIJavaOptAtomType$,IGiKbToolObj>();
			allTool = map;
			IGiKbTool[] recList = schema.getGiKbBackingStore().getTableTool().readAllDerived( null );
			IGiKbTool rec;
			IGiKbToolObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolObj realised = (IGiKbToolObj)obj.realise();
			}
		}
		int len = allTool.size();
		IGiKbToolObj arr[] = new IGiKbToolObj[len];
		Iterator<IGiKbToolObj> valIter = allTool.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolObj> arrayList = new ArrayList<IGiKbToolObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolObj> cmp = new Comparator<IGiKbToolObj>() {
			@Override
			public int compare( IGiKbToolObj lhs, IGiKbToolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolObj> readCachedAllTool() {
		final String S_ProcName = "readCachedAllTool";
		ArrayList<IGiKbToolObj> arrayList = new ArrayList<IGiKbToolObj>();
		if( allTool != null ) {
			int len = allTool.size();
			IGiKbToolObj arr[] = new IGiKbToolObj[len];
			Iterator<IGiKbToolObj> valIter = allTool.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbToolObj> cmp = new Comparator<IGiKbToolObj>() {
			public int compare( IGiKbToolObj lhs, IGiKbToolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbToolObj readToolByIdIdx( short Id )
	{
		return( readToolByIdIdx( Id,
			false ) );
	}

	@Override
	public IGiKbToolObj readToolByIdIdx( short Id, boolean forceRead )
	{
		IGiKbToolObj obj = readTool( Id, forceRead );
		return( obj );
	}

	@Override
	public IGiKbToolObj readToolByNameIdx( String Name )
	{
		return( readToolByNameIdx( Name,
			false ) );
	}

	@Override
	public IGiKbToolObj readToolByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbToolByNameIdxKey,
				IGiKbToolObj >();
		}
		IGiKbToolByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbToolObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbTool rec = schema.getGiKbBackingStore().getTableTool().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getToolTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbToolObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbToolObj> readToolByReplacesIdx( Short ReplacesId )
	{
		return( readToolByReplacesIdx( ReplacesId,
			false ) );
	}

	@Override
	public List<IGiKbToolObj> readToolByReplacesIdx( Short ReplacesId,
		boolean forceRead )
	{
		final String S_ProcName = "readToolByReplacesIdx";
		IGiKbToolByReplacesIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
		key.setOptionalReplacesId( ReplacesId );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> dict;
		if( indexByReplacesIdx == null ) {
			indexByReplacesIdx = new HashMap< IGiKbToolByReplacesIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolObj > >();
		}
		if( ( ! forceRead ) && indexByReplacesIdx.containsKey( key ) ) {
			dict = indexByReplacesIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolObj>();
			IGiKbToolObj obj;
			IGiKbTool[] recList = schema.getGiKbBackingStore().getTableTool().readDerivedByReplacesIdx( null,
				ReplacesId );
			IGiKbTool rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolObj realised = (IGiKbToolObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByReplacesIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolObj arr[] = new IGiKbToolObj[len];
		Iterator<IGiKbToolObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolObj> arrayList = new ArrayList<IGiKbToolObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolObj> cmp = new Comparator<IGiKbToolObj>() {
			@Override
			public int compare( IGiKbToolObj lhs, IGiKbToolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbToolObj readCachedToolByIdIdx( short Id )
	{
		IGiKbToolObj obj = null;
		obj = readCachedTool( Id );
		return( obj );
	}

	@Override
	public IGiKbToolObj readCachedToolByNameIdx( String Name )
	{
		IGiKbToolObj obj = null;
		IGiKbToolByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbToolObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbToolObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbToolObj> readCachedToolByReplacesIdx( Short ReplacesId )
	{
		final String S_ProcName = "readCachedToolByReplacesIdx";
		IGiKbToolByReplacesIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
		key.setOptionalReplacesId( ReplacesId );
		ArrayList<IGiKbToolObj> arrayList = new ArrayList<IGiKbToolObj>();
		if( indexByReplacesIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> dict;
			if( indexByReplacesIdx.containsKey( key ) ) {
				dict = indexByReplacesIdx.get( key );
				int len = dict.size();
				IGiKbToolObj arr[] = new IGiKbToolObj[len];
				Iterator<IGiKbToolObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolObj obj;
			Iterator<IGiKbToolObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolObj> cmp = new Comparator<IGiKbToolObj>() {
			@Override
			public int compare( IGiKbToolObj lhs, IGiKbToolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeToolByIdIdx( short Id )
	{
		IGiKbToolObj obj = readCachedToolByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeToolByNameIdx( String Name )
	{
		IGiKbToolObj obj = readCachedToolByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeToolByReplacesIdx( Short ReplacesId )
	{
		final String S_ProcName = "deepDisposeToolByReplacesIdx";
		IGiKbToolObj obj;
		List<IGiKbToolObj> arrayList = readCachedToolByReplacesIdx( ReplacesId );
		if( arrayList != null )  {
			Iterator<IGiKbToolObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbToolObj updateTool( IGiKbToolObj Obj ) {
		IGiKbToolObj obj = Obj;
		schema.getGiKbBackingStore().getTableTool().updateTool( null,
			Obj.getToolRec() );
		obj = (IGiKbToolObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTool( IGiKbToolObj Obj ) {
		IGiKbToolObj obj = Obj;
		schema.getGiKbBackingStore().getTableTool().deleteTool( null,
			obj.getToolRec() );
		Obj.forget();
	}

	@Override
	public void deleteToolByIdIdx( short Id )
	{
		IGiKbToolObj obj = readTool(Id);
		if( obj != null ) {
			IGiKbToolEditObj editObj = (IGiKbToolEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbToolEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeToolByIdIdx( Id );
	}

	@Override
	public void deleteToolByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbToolByNameIdxKey,
				IGiKbToolObj >();
		}
		IGiKbToolByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbToolObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableTool().deleteToolByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableTool().deleteToolByNameIdx( null,
				Name );
		}
		deepDisposeToolByNameIdx( Name );
	}

	@Override
	public void deleteToolByReplacesIdx( Short ReplacesId )
	{
		IGiKbToolByReplacesIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTool().newByReplacesIdxKey();
		key.setOptionalReplacesId( ReplacesId );
		if( indexByReplacesIdx == null ) {
			indexByReplacesIdx = new HashMap< IGiKbToolByReplacesIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolObj > >();
		}
		if( indexByReplacesIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolObj> dict = indexByReplacesIdx.get( key );
			schema.getGiKbBackingStore().getTableTool().deleteToolByReplacesIdx( null,
				ReplacesId );
			Iterator<IGiKbToolObj> iter = dict.values().iterator();
			IGiKbToolObj obj;
			List<IGiKbToolObj> toForget = new LinkedList<IGiKbToolObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByReplacesIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableTool().deleteToolByReplacesIdx( null,
				ReplacesId );
		}
		deepDisposeToolByReplacesIdx( ReplacesId );
	}
}
