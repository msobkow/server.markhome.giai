// Description: Java 25 Table Object implementation for SecGroupForm.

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

public class GiKbSecGroupFormTableObj
	implements IGiKbSecGroupFormTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecGroupForm.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecGroupForm.CLASS_CODE;
	private Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> members;
	private Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> allSecGroupForm;
	private Map< IGiKbSecGroupFormByClusterIdxKey,
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > > indexByClusterIdx;
	private Map< IGiKbSecGroupFormByGroupIdxKey,
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > > indexByGroupIdx;
	private Map< IGiKbSecGroupFormByAppIdxKey,
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > > indexByAppIdx;
	private Map< IGiKbSecGroupFormByFormIdxKey,
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > > indexByFormIdx;
	private Map< IGiKbSecGroupFormByUFormIdxKey,
		IGiKbSecGroupFormObj > indexByUFormIdx;
	public static String TABLE_NAME = "SecGroupForm";
	public static String TABLE_DBNAME = "secgrpfrm";

	public GiKbSecGroupFormTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
		allSecGroupForm = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByAppIdx = null;
		indexByFormIdx = null;
		indexByUFormIdx = null;
	}

	public GiKbSecGroupFormTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
		allSecGroupForm = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByAppIdx = null;
		indexByFormIdx = null;
		indexByUFormIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecGroupFormTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecGroupFormTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecGroupForm = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByAppIdx = null;
		indexByFormIdx = null;
		indexByUFormIdx = null;
		List<IGiKbSecGroupFormObj> toForget = new LinkedList<IGiKbSecGroupFormObj>();
		IGiKbSecGroupFormObj cur = null;
		Iterator<IGiKbSecGroupFormObj> iter = members.values().iterator();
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
	 *	GiKbSecGroupFormObj.
	 */
	@Override
	public IGiKbSecGroupFormObj newInstance() {
		IGiKbSecGroupFormObj inst = new GiKbSecGroupFormObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecGroupFormObj.
	 */
	@Override
	public IGiKbSecGroupFormEditObj newEditInstance( IGiKbSecGroupFormObj orig ) {
		IGiKbSecGroupFormEditObj edit = new GiKbSecGroupFormEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecGroupFormObj constructByClassCode( int backingClassCode ) {
		IGiKbSecGroupFormObj obj = null;
		if( backingClassCode == IGiKbSecGroupForm.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecGroupFormTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupFormObj realiseSecGroupForm( IGiKbSecGroupFormObj Obj ) {
		IGiKbSecGroupFormObj obj = Obj;
		IGiKbSecGroupFormPKey pkey = obj.getPKey();
		IGiKbSecGroupFormObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecGroupFormObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGroupFormByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.remove( keepObj.getPKey() );
					if( mapGroupIdx.size() <= 0 ) {
						indexByGroupIdx.remove( keyGroupIdx );
					}
				}
			}

			if( indexByAppIdx != null ) {
				IGiKbSecGroupFormByAppIdxKey keyAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
				keyAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapAppIdx = indexByAppIdx.get( keyAppIdx );
				if( mapAppIdx != null ) {
					mapAppIdx.remove( keepObj.getPKey() );
					if( mapAppIdx.size() <= 0 ) {
						indexByAppIdx.remove( keyAppIdx );
					}
				}
			}

			if( indexByFormIdx != null ) {
				IGiKbSecGroupFormByFormIdxKey keyFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
				keyFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapFormIdx = indexByFormIdx.get( keyFormIdx );
				if( mapFormIdx != null ) {
					mapFormIdx.remove( keepObj.getPKey() );
					if( mapFormIdx.size() <= 0 ) {
						indexByFormIdx.remove( keyFormIdx );
					}
				}
			}

			if( indexByUFormIdx != null ) {
				IGiKbSecGroupFormByUFormIdxKey keyUFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
				keyUFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUFormIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				indexByUFormIdx.remove( keyUFormIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGroupFormByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAppIdx != null ) {
				IGiKbSecGroupFormByAppIdxKey keyAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
				keyAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapAppIdx = indexByAppIdx.get( keyAppIdx );
				if( mapAppIdx != null ) {
					mapAppIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFormIdx != null ) {
				IGiKbSecGroupFormByFormIdxKey keyFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
				keyFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapFormIdx = indexByFormIdx.get( keyFormIdx );
				if( mapFormIdx != null ) {
					mapFormIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUFormIdx != null ) {
				IGiKbSecGroupFormByUFormIdxKey keyUFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
				keyUFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUFormIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				indexByUFormIdx.put( keyUFormIdx, keepObj );
			}

			if( allSecGroupForm != null ) {
				allSecGroupForm.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecGroupForm != null ) {
				allSecGroupForm.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGroupFormByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAppIdx != null ) {
				IGiKbSecGroupFormByAppIdxKey keyAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
				keyAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapAppIdx = indexByAppIdx.get( keyAppIdx );
				if( mapAppIdx != null ) {
					mapAppIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFormIdx != null ) {
				IGiKbSecGroupFormByFormIdxKey keyFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
				keyFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > mapFormIdx = indexByFormIdx.get( keyFormIdx );
				if( mapFormIdx != null ) {
					mapFormIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUFormIdx != null ) {
				IGiKbSecGroupFormByUFormIdxKey keyUFormIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
				keyUFormIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUFormIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUFormIdx.setRequiredSecFormId( keepObj.getRequiredSecFormId() );
				indexByUFormIdx.put( keyUFormIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecGroupFormObj createSecGroupForm( IGiKbSecGroupFormObj Obj ) {
		IGiKbSecGroupFormObj obj = Obj;
		IGiKbSecGroupForm rec = obj.getSecGroupFormRec();
		schema.getGiKbBackingStore().getTableSecGroupForm().createSecGroupForm(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupForm( IGiKbSecGroupFormPKey pkey ) {
		return( readSecGroupForm( pkey, false ) );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupForm( IGiKbSecGroupFormPKey pkey, boolean forceRead ) {
		IGiKbSecGroupFormObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecGroupForm readRec = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecGroupFormId() );
			if( readRec != null ) {
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecGroupFormObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId ) {
		return( readSecGroupForm( ClusterId,
			SecGroupFormId, false ) );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId, boolean forceRead ) {
		IGiKbSecGroupFormObj obj = null;
		IGiKbSecGroupForm readRec = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByIdIdx( null,
			ClusterId,
			SecGroupFormId );
		if( readRec != null ) {
				obj = schema.getSecGroupFormTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecGroupFormObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupFormObj readCachedSecGroupForm( IGiKbSecGroupFormPKey pkey ) {
		IGiKbSecGroupFormObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecGroupForm( IGiKbSecGroupFormObj obj )
	{
		final String S_ProcName = "GiKbSecGroupFormTableObj.reallyDeepDisposeSecGroupForm() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecGroupFormPKey pkey = obj.getPKey();
		IGiKbSecGroupFormObj existing = readCachedSecGroupForm( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecGroupFormByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecGroupFormByGroupIdxKey keyGroupIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		IGiKbSecGroupFormByAppIdxKey keyAppIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
		keyAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		IGiKbSecGroupFormByFormIdxKey keyFormIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
		keyFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );

		IGiKbSecGroupFormByUFormIdxKey keyUFormIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
		keyUFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUFormIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );



		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByGroupIdx != null ) {
			if( indexByGroupIdx.containsKey( keyGroupIdx ) ) {
				indexByGroupIdx.get( keyGroupIdx ).remove( pkey );
				if( indexByGroupIdx.get( keyGroupIdx ).size() <= 0 ) {
					indexByGroupIdx.remove( keyGroupIdx );
				}
			}
		}

		if( indexByAppIdx != null ) {
			if( indexByAppIdx.containsKey( keyAppIdx ) ) {
				indexByAppIdx.get( keyAppIdx ).remove( pkey );
				if( indexByAppIdx.get( keyAppIdx ).size() <= 0 ) {
					indexByAppIdx.remove( keyAppIdx );
				}
			}
		}

		if( indexByFormIdx != null ) {
			if( indexByFormIdx.containsKey( keyFormIdx ) ) {
				indexByFormIdx.get( keyFormIdx ).remove( pkey );
				if( indexByFormIdx.get( keyFormIdx ).size() <= 0 ) {
					indexByFormIdx.remove( keyFormIdx );
				}
			}
		}

		if( indexByUFormIdx != null ) {
			indexByUFormIdx.remove( keyUFormIdx );
		}


	}
	@Override
	public void deepDisposeSecGroupForm( IGiKbSecGroupFormPKey pkey ) {
		IGiKbSecGroupFormObj obj = readCachedSecGroupForm( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGroupFormObj lockSecGroupForm( IGiKbSecGroupFormPKey pkey ) {
		IGiKbSecGroupFormObj locked = null;
		IGiKbSecGroupForm lockRec = schema.getGiKbBackingStore().getTableSecGroupForm().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecGroupFormTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecGroupFormObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecGroupForm", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readAllSecGroupForm() {
		return( readAllSecGroupForm( false ) );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readAllSecGroupForm( boolean forceRead ) {
		final String S_ProcName = "readAllSecGroupForm";
		if( ( allSecGroupForm == null ) || forceRead ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> map = new HashMap<IGiKbSecGroupFormPKey,IGiKbSecGroupFormObj>();
			allSecGroupForm = map;
			IGiKbSecGroupForm[] recList = schema.getGiKbBackingStore().getTableSecGroupForm().readAllDerived( null );
			IGiKbSecGroupForm rec;
			IGiKbSecGroupFormObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupFormObj realised = (IGiKbSecGroupFormObj)obj.realise();
			}
		}
		int len = allSecGroupForm.size();
		IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
		Iterator<IGiKbSecGroupFormObj> valIter = allSecGroupForm.values().iterator();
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
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readCachedAllSecGroupForm() {
		final String S_ProcName = "readCachedAllSecGroupForm";
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>();
		if( allSecGroupForm != null ) {
			int len = allSecGroupForm.size();
			IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
			Iterator<IGiKbSecGroupFormObj> valIter = allSecGroupForm.values().iterator();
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
		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId )
	{
		return( readSecGroupFormByIdIdx( ClusterId,
			SecGroupFormId,
			false ) );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId, boolean forceRead )
	{
		IGiKbSecGroupFormPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupFormId( SecGroupFormId );
		IGiKbSecGroupFormObj obj = readSecGroupForm( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId )
	{
		return( readSecGroupFormByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupFormByClusterIdx";
		IGiKbSecGroupFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGroupFormByClusterIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
			IGiKbSecGroupFormObj obj;
			IGiKbSecGroupForm[] recList = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecGroupForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupFormObj realised = (IGiKbSecGroupFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
		Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		return( readSecGroupFormByGroupIdx( ClusterId,
			SecGroupId,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupFormByGroupIdx";
		IGiKbSecGroupFormByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGroupFormByGroupIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( ( ! forceRead ) && indexByGroupIdx.containsKey( key ) ) {
			dict = indexByGroupIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
			IGiKbSecGroupFormObj obj;
			IGiKbSecGroupForm[] recList = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByGroupIdx( null,
				ClusterId,
				SecGroupId );
			IGiKbSecGroupForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupFormObj realised = (IGiKbSecGroupFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGroupIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
		Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId )
	{
		return( readSecGroupFormByAppIdx( ClusterId,
			SecAppId,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupFormByAppIdx";
		IGiKbSecGroupFormByAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
		if( indexByAppIdx == null ) {
			indexByAppIdx = new HashMap< IGiKbSecGroupFormByAppIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( ( ! forceRead ) && indexByAppIdx.containsKey( key ) ) {
			dict = indexByAppIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
			IGiKbSecGroupFormObj obj;
			IGiKbSecGroupForm[] recList = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByAppIdx( null,
				ClusterId,
				SecAppId );
			IGiKbSecGroupForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupFormObj realised = (IGiKbSecGroupFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByAppIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
		Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId )
	{
		return( readSecGroupFormByFormIdx( ClusterId,
			SecFormId,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupFormByFormIdx";
		IGiKbSecGroupFormByFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
		if( indexByFormIdx == null ) {
			indexByFormIdx = new HashMap< IGiKbSecGroupFormByFormIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( ( ! forceRead ) && indexByFormIdx.containsKey( key ) ) {
			dict = indexByFormIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj>();
			IGiKbSecGroupFormObj obj;
			IGiKbSecGroupForm[] recList = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByFormIdx( null,
				ClusterId,
				SecFormId );
			IGiKbSecGroupForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupFormObj realised = (IGiKbSecGroupFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByFormIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
		Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		return( readSecGroupFormByUFormIdx( ClusterId,
			SecGroupId,
			SecFormId,
			false ) );
	}

	@Override
	public IGiKbSecGroupFormObj readSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId, boolean forceRead )
	{
		if( indexByUFormIdx == null ) {
			indexByUFormIdx = new HashMap< IGiKbSecGroupFormByUFormIdxKey,
				IGiKbSecGroupFormObj >();
		}
		IGiKbSecGroupFormByUFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecFormId( SecFormId );
		IGiKbSecGroupFormObj obj = null;
		if( ( ! forceRead ) && indexByUFormIdx.containsKey( key ) ) {
			obj = indexByUFormIdx.get( key );
		}
		else {
			IGiKbSecGroupForm rec = schema.getGiKbBackingStore().getTableSecGroupForm().readDerivedByUFormIdx( null,
				ClusterId,
				SecGroupId,
				SecFormId );
			if( rec != null ) {
				obj = schema.getSecGroupFormTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecGroupFormObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupFormObj readCachedSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId )
	{
		IGiKbSecGroupFormObj obj = null;
		IGiKbSecGroupFormPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupFormId( SecGroupFormId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupFormId( SecGroupFormId );
		obj = readCachedSecGroupForm( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readCachedSecGroupFormByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecGroupFormByClusterIdx";
		IGiKbSecGroupFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
				Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupFormObj obj;
			Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readCachedSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "readCachedSecGroupFormByGroupIdx";
		IGiKbSecGroupFormByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>();
		if( indexByGroupIdx != null ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
			if( indexByGroupIdx.containsKey( key ) ) {
				dict = indexByGroupIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
				Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupFormObj obj;
			Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readCachedSecGroupFormByAppIdx( long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "readCachedSecGroupFormByAppIdx";
		IGiKbSecGroupFormByAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>();
		if( indexByAppIdx != null ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
			if( indexByAppIdx.containsKey( key ) ) {
				dict = indexByAppIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
				Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupFormObj obj;
			Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGroupFormObj> readCachedSecGroupFormByFormIdx( long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "readCachedSecGroupFormByFormIdx";
		IGiKbSecGroupFormByFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		ArrayList<IGiKbSecGroupFormObj> arrayList = new ArrayList<IGiKbSecGroupFormObj>();
		if( indexByFormIdx != null ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict;
			if( indexByFormIdx.containsKey( key ) ) {
				dict = indexByFormIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupFormObj arr[] = new IGiKbSecGroupFormObj[len];
				Iterator<IGiKbSecGroupFormObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupFormObj obj;
			Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupFormObj> cmp = new Comparator<IGiKbSecGroupFormObj>() {
			@Override
			public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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
					IGiKbSecGroupFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGroupFormObj readCachedSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		IGiKbSecGroupFormObj obj = null;
		IGiKbSecGroupFormByUFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecFormId( SecFormId );
		if( indexByUFormIdx != null ) {
			if( indexByUFormIdx.containsKey( key ) ) {
				obj = indexByUFormIdx.get( key );
			}
			else {
				Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecGroupFormObj> valIter = members.values().iterator();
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
	public void deepDisposeSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId )
	{
		IGiKbSecGroupFormObj obj = readCachedSecGroupFormByIdIdx( ClusterId,
				SecGroupFormId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecGroupFormByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecGroupFormByClusterIdx";
		IGiKbSecGroupFormObj obj;
		List<IGiKbSecGroupFormObj> arrayList = readCachedSecGroupFormByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "deepDisposeSecGroupFormByGroupIdx";
		IGiKbSecGroupFormObj obj;
		List<IGiKbSecGroupFormObj> arrayList = readCachedSecGroupFormByGroupIdx( ClusterId,
				SecGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupFormByAppIdx( long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "deepDisposeSecGroupFormByAppIdx";
		IGiKbSecGroupFormObj obj;
		List<IGiKbSecGroupFormObj> arrayList = readCachedSecGroupFormByAppIdx( ClusterId,
				SecAppId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupFormByFormIdx( long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "deepDisposeSecGroupFormByFormIdx";
		IGiKbSecGroupFormObj obj;
		List<IGiKbSecGroupFormObj> arrayList = readCachedSecGroupFormByFormIdx( ClusterId,
				SecFormId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		IGiKbSecGroupFormObj obj = readCachedSecGroupFormByUFormIdx( ClusterId,
				SecGroupId,
				SecFormId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGroupFormObj updateSecGroupForm( IGiKbSecGroupFormObj Obj ) {
		IGiKbSecGroupFormObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGroupForm().updateSecGroupForm( null,
			Obj.getSecGroupFormRec() );
		obj = (IGiKbSecGroupFormObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecGroupForm( IGiKbSecGroupFormObj Obj ) {
		IGiKbSecGroupFormObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupForm( null,
			obj.getSecGroupFormRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId )
	{
		IGiKbSecGroupFormObj obj = readSecGroupForm(ClusterId,
				SecGroupFormId);
		if( obj != null ) {
			IGiKbSecGroupFormEditObj editObj = (IGiKbSecGroupFormEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecGroupFormEditObj)obj.beginEdit();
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
		deepDisposeSecGroupFormByIdIdx( ClusterId,
				SecGroupFormId );
	}

	@Override
	public void deleteSecGroupFormByClusterIdx( long ClusterId )
	{
		IGiKbSecGroupFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGroupFormByClusterIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecGroupFormObj> iter = dict.values().iterator();
			IGiKbSecGroupFormObj obj;
			List<IGiKbSecGroupFormObj> toForget = new LinkedList<IGiKbSecGroupFormObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecGroupFormByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGroupFormByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGroupFormByGroupIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( indexByGroupIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict = indexByGroupIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByGroupIdx( null,
				ClusterId,
				SecGroupId );
			Iterator<IGiKbSecGroupFormObj> iter = dict.values().iterator();
			IGiKbSecGroupFormObj obj;
			List<IGiKbSecGroupFormObj> toForget = new LinkedList<IGiKbSecGroupFormObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGroupIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByGroupIdx( null,
				ClusterId,
				SecGroupId );
		}
		deepDisposeSecGroupFormByGroupIdx( ClusterId,
				SecGroupId );
	}

	@Override
	public void deleteSecGroupFormByAppIdx( long ClusterId,
		int SecAppId )
	{
		IGiKbSecGroupFormByAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		if( indexByAppIdx == null ) {
			indexByAppIdx = new HashMap< IGiKbSecGroupFormByAppIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( indexByAppIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict = indexByAppIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByAppIdx( null,
				ClusterId,
				SecAppId );
			Iterator<IGiKbSecGroupFormObj> iter = dict.values().iterator();
			IGiKbSecGroupFormObj obj;
			List<IGiKbSecGroupFormObj> toForget = new LinkedList<IGiKbSecGroupFormObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByAppIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByAppIdx( null,
				ClusterId,
				SecAppId );
		}
		deepDisposeSecGroupFormByAppIdx( ClusterId,
				SecAppId );
	}

	@Override
	public void deleteSecGroupFormByFormIdx( long ClusterId,
		int SecFormId )
	{
		IGiKbSecGroupFormByFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		if( indexByFormIdx == null ) {
			indexByFormIdx = new HashMap< IGiKbSecGroupFormByFormIdxKey,
				Map< IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj > >();
		}
		if( indexByFormIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupFormPKey, IGiKbSecGroupFormObj> dict = indexByFormIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByFormIdx( null,
				ClusterId,
				SecFormId );
			Iterator<IGiKbSecGroupFormObj> iter = dict.values().iterator();
			IGiKbSecGroupFormObj obj;
			List<IGiKbSecGroupFormObj> toForget = new LinkedList<IGiKbSecGroupFormObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByFormIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByFormIdx( null,
				ClusterId,
				SecFormId );
		}
		deepDisposeSecGroupFormByFormIdx( ClusterId,
				SecFormId );
	}

	@Override
	public void deleteSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		if( indexByUFormIdx == null ) {
			indexByUFormIdx = new HashMap< IGiKbSecGroupFormByUFormIdxKey,
				IGiKbSecGroupFormObj >();
		}
		IGiKbSecGroupFormByUFormIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newByUFormIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecFormId( SecFormId );
		IGiKbSecGroupFormObj obj = null;
		if( indexByUFormIdx.containsKey( key ) ) {
			obj = indexByUFormIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByUFormIdx( null,
				ClusterId,
				SecGroupId,
				SecFormId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroupForm().deleteSecGroupFormByUFormIdx( null,
				ClusterId,
				SecGroupId,
				SecFormId );
		}
		deepDisposeSecGroupFormByUFormIdx( ClusterId,
				SecGroupId,
				SecFormId );
	}
}
